

\# Assignment 3 – Git Fundamentals and Collaboration



\## 1. Objective



To understand Git fundamentals, branching, merging, merge conflict resolution, .gitignore configuration and remote repository operations using GitHub.



\## 2. Student Record Application



Created a Java console-based Student Record Management Application.



\### Features

\- Add student records.

\- Display all students.

\- Search students using Student ID.

\- Count total students.

\- Exit the application.



\### Technologies Used

\- Java

\- Git

\- GitHub



\### Compile and Run



```bash

javac StudentRecordApp.java

java StudentRecordApp

```



\## 3. Git Repository and README



Created the Student Record Application inside the HCL-TRAINING repository.



Added README.md containing project information, features, technologies and execution instructions.



Initial commit:



```text

b8c1226 – Add Student Record Application

```



\## 4. Feature Branch and Merge



Created a separate feature branch:



```bash

git checkout -b feature-add-student-count

```



Implemented the student count feature and committed the changes.



Commit:



```text

154bb5c – Add student count feature

```



Merged the feature branch into the assignment branch:



```bash

git checkout assignment-3-git-fundamentals

git merge feature-add-student-count

```



The feature was successfully merged using a fast-forward merge.



\## 5. Merge Conflict Creation and Resolution



Created two branches:



\- conflict-branch-one

\- conflict-branch-two



Modified the same project description line in README.md with different content in both branches.



Merged the first branch into the second:



```bash

git merge conflict-branch-one

```



Git detected a content conflict in README.md.



\### Conflict Resolution



1\. Opened README.md.

2\. Identified the conflicting lines.

3\. Removed Git conflict markers.

4\. Added a final project description.

5\. Staged and committed the resolved file.



Resolution commit:



```text

c453d6d – Resolve README merge conflict

```



Merged the resolved branch into the assignment branch successfully.



\## 6. Java/Maven .gitignore



Configured the root .gitignore file to exclude unnecessary files.



Rules include:



\- Java compiled files (\*.class)

\- JAR, WAR and EAR files

\- Maven target directory

\- IDE configuration files

\- Operating system files



Commit:



```text

7829838 – Add Java and Maven gitignore rules

```



\## 7. Remote Repository Operations



Connected the local repository to GitHub.



Remote repository:



https://github.com/KABILANRAMESH/HCL-TRAINING



Verified the remote:



```bash

git remote -v

```



Pushed the assignment branch:



```bash

git push -u origin assignment-3-git-fundamentals

```



Retrieved remote updates:



```bash

git fetch origin

```



Pulled the latest changes:



```bash

git pull origin assignment-3-git-fundamentals

```



Git confirmed that the local branch was already up to date.



\## 8. Important Git Commands Learned



| Command | Purpose |

|---|---|

| git init | Initialize a repository |

| git add | Stage changes |

| git commit | Save changes |

| git status | Check repository status |

| git branch | List branches |

| git checkout -b | Create and switch branch |

| git merge | Merge branches |

| git log | View commit history |

| git remote -v | View remote repository |

| git push | Upload commits |

| git fetch | Download remote updates |

| git pull | Download and integrate updates |



\## 9. Conclusion



Successfully completed the Git Fundamentals and Collaboration assignment.



Learned repository management, commits, feature branching, fast-forward merging, merge conflict creation and resolution, .gitignore configuration, and remote repository operations using GitHub.



