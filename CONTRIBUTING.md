# Contributing Guidelines

Thank you for your interest in contributing to this project! To ensure a smooth collaboration and a clean history, please follow the guidelines below regarding commit messages and file management.

## GIT Commit Convention

We use a strict naming convention for commit messages to keep the project history readable and organized.

### 1. The Format

Every commit message must follow this structure:

`[Action] [Path or Scope]`

* **Action**: One of the allowed prefixes (see below).
* **Path**: The relative path to the file concerned.
* **Scope**: If adding a major feature that spans many files, use the feature name instead of a file path.

### 2. Allowed Actions (Prefixes)

| Action   | Description | Usage Context |
| :------- | :---------- | :------------ |
| **Add** | Create      | Used when creating a new file, folder, or distinct feature. |
| **Update**| Modify      | Used when editing or fixing existing code/files. |
| **Delete**| Remove      | Used when removing a file or deprecating a functionality. |

### 3. Syntax & Multi-file Commits

If your commit impacts multiple files or requires different actions, use the following separators:

* **Comma (`,`)**: Separates multiple files under the **same** action.
* **Semicolon (`;`)**: Separates distinct **actions** within the same message.

>>> [!warning] WARNING
>>> Please Limit the distinct actions on your commit  

---

## Examples

### Single file operation
Creating a new HTML file:
```text
Add site.html
