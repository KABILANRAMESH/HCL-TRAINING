# Production Monitoring Checklist

## 1. Availability
- [ ] Check application availability.
- [ ] Monitor application health endpoint.
- [ ] Check server status.

## 2. Latency
- [ ] Monitor API response time.
- [ ] Identify slow API requests.
- [ ] Check database response time.

## 3. Errors
- [ ] Monitor HTTP 4xx errors.
- [ ] Monitor HTTP 5xx errors.
- [ ] Review application ERROR logs.
- [ ] Check validation failures.

## 4. Resource Usage
- [ ] Monitor CPU utilization.
- [ ] Monitor JVM memory usage.
- [ ] Check disk space.
- [ ] Monitor database connections.

## 5. Security and Logging
- [ ] Never log passwords or tokens.
- [ ] Remove unnecessary personal information.
- [ ] Include correlation IDs in logs.
- [ ] Review logs regularly.