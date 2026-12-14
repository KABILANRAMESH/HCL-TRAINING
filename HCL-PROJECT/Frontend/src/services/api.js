
const API_BASE_URL = 'http://localhost:8080/api/v1'

export async function apiRequest(path, token, options = {}) {
    const response = await fetch(`${API_BASE_URL}${path}`, {
        ...options,
        headers: {
            ...(options.body ? { 'Content-Type': 'application/json' } : {}),
            ...(token ? { Authorization: `Bearer ${token}` } : {}),
            ...options.headers,
        },
    })

    const responseText = await response.text()
    let data = null

    if (responseText) {
        try {
            data = JSON.parse(responseText)
        } catch {
            data = responseText
        }
    }

    if (!response.ok) {
        const message =
            typeof data === 'object' && data !== null
                ? data.message || data.error || data.detail
                : data

        throw new Error(
            message || `Request failed with status ${response.status}.`,
        )
    }

    return data
}

export function getErrorMessage(error) {
    if (error.message === 'Failed to fetch') {
        return 'Cannot connect to the backend. Check that Spring Boot is running on port 8080.'
    }

    return error.message || 'Something went wrong.'
}
