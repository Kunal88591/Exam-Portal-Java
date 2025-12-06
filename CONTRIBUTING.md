# Contributing to Exam Portal

First off, thanks for taking the time to contribute! ❤️

## Code of Conduct

This project and everyone participating in it is governed by our Code of Conduct. By participating, you are expected to uphold this code.

## How Can I Contribute?

### Reporting Bugs

Before creating bug reports, please check if the bug has already been reported. When you are creating a bug report, please include as many details as possible:

- **Use a clear and descriptive title**
- **Describe the exact steps which reproduce the problem** in as many details as possible
- **Provide specific examples to demonstrate the steps**
- **Describe the behavior you observed after following the steps**
- **Explain which behavior you expected to see instead and why**
- **Include screenshots and animated GIFs if possible**
- **Include your system information** (OS, Java version, MySQL version, etc.)

### Suggesting Enhancements

Enhancement suggestions are tracked as GitHub issues. When creating an enhancement suggestion, please include:

- **Use a clear and descriptive title**
- **Provide a step-by-step description of the suggested enhancement** with as many details as possible
- **Provide specific examples to demonstrate the steps**
- **Describe the current behavior and expected behavior**
- **List some other applications where this enhancement exists if applicable**

### Pull Requests

- Fill in the required template
- Follow the Java style guide
- End all files with a newline
- Write clear, meaningful commit messages
- Document any new code with JavaDoc comments

## Styleguides

### Git Commit Messages

- Use the present tense ("Add feature" not "Added feature")
- Use the imperative mood ("Move cursor to..." not "Moves cursor to...")
- Limit the first line to 72 characters or less
- Reference issues and pull requests liberally after the first line
- Consider starting the commit message with an applicable emoji:
  - 🎨 `:art:` when improving the format/structure of the code
  - 🚀 `:rocket:` when improving performance
  - 📝 `:memo:` when writing docs
  - 🐛 `:bug:` when fixing a bug
  - ✨ `:sparkles:` when introducing a new feature
  - 🧪 `:test_tube:` when adding tests
  - 🔒 `:lock:` when dealing with security
  - ⬆️ `:arrow_up:` when upgrading dependencies
  - ⬇️ `:arrow_down:` when downgrading dependencies
  - 🗑️ `:wastebasket:` when removing code or files

### Java Style Guide

- Use consistent indentation (4 spaces)
- Use meaningful variable names
- Keep methods small and focused (ideally under 30 lines)
- Add JavaDoc comments for public methods and classes
- Follow Java naming conventions:
  - Classes: `PascalCase`
  - Methods/Variables: `camelCase`
  - Constants: `UPPER_SNAKE_CASE`
- Avoid deep nesting (max 3 levels)
- Use try-with-resources for closing resources
- Add null checks where necessary

Example:

```java
/**
 * Calculates the total score for a student exam attempt.
 * 
 * @param attemptId the ID of the exam attempt
 * @return the calculated score
 * @throws SQLException if database operation fails
 */
public int calculateScore(int attemptId) throws SQLException {
    // Implementation here
}
```

### Documentation Style Guide

- Use Markdown for documentation
- Use clear, concise language
- Include code examples where relevant
- Keep lines to a reasonable length (80 characters max for readability)

## Local Development Setup

### Prerequisites
- JDK 8 or higher
- MySQL 5.7 or higher
- Apache Ant or Maven
- Git

### Steps to Setup Development Environment

1. Fork and clone the repository:
```bash
git clone https://github.com/YOUR-USERNAME/Exam-Portal-Java.git
cd Exam-Portal-Java
```

2. Create a new branch for your work:
```bash
git checkout -b feature/your-feature-name
```

3. Set up the database (see README.md)

4. Make your changes and test them

5. Commit and push your changes:
```bash
git add .
git commit -m "Add feature: your feature description"
git push origin feature/your-feature-name
```

6. Create a Pull Request with a clear description

## Testing

Before submitting a PR, please test your changes:

- Test with different Java versions (8, 11, 17)
- Test with different MySQL versions (5.7, 8.0)
- Test UI components manually in the Swing GUI
- Test database operations thoroughly
- Test edge cases and error scenarios

## Review Process

- All submissions require review before merging
- Reviewers may ask for changes, clarifications, or improvements
- Once approved, your PR will be merged by a maintainer

## Recognition

Contributors will be recognized in the README.md and release notes.

## Questions?

Feel free to open an issue or contact the maintainers directly.

---

Thank you for contributing to make this project better! 🙌
