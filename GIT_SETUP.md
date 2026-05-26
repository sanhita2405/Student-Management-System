# Git & GitHub Setup Guide

Complete guide to set up Git version control and push to GitHub.

---

## Prerequisites

- Git installed on your system ([Download](https://git-scm.com/))
- GitHub account ([Create account](https://github.com/signup))

---

## Step 1: Configure Git (First Time Only)

```bash
# Set your Git username
git config --global user.name "Your Name"

# Set your email
git config --global user.email "your.email@example.com"

# Verify configuration
git config --list
```

---

## Step 2: Initialize Repository Locally

The `.git` folder has already been created. To reinitialize:

```bash
# Navigate to project directory
cd student-management

# Initialize repository (if not already done)
git init

# Check status
git status
```

---

## Step 3: Stage Files

```bash
# Add all files
git add .

# Or add specific files
git add src/
git add README.md
git add .gitignore

# Verify staged files
git status
```

---

## Step 4: Create Initial Commit

```bash
# Create commit
git commit -m "Initial commit: Student Management System project

- Core Java application with JDBC
- CRUD operations for student management
- MySQL database integration
- Menu-driven console interface
- Comprehensive documentation"

# View commit history
git log --oneline
```

---

## Step 5: Create GitHub Repository

1. Go to [GitHub](https://github.com/)
2. Click **New Repository** button
3. Fill in details:
   - **Repository name:** `student-management-system`
   - **Description:** "Professional Java-based Student Management System for internship portfolio"
   - **Visibility:** Public (for portfolio)
   - **Initialize repository:** NO (we already have local repo)
   - **Add .gitignore:** NO (we already have one)
   - **Add license:** YES (choose MIT License)

4. Click **Create repository**

---

## Step 6: Connect Local to Remote Repository

```bash
# Add remote repository
git remote add origin https://github.com/YOUR_USERNAME/student-management-system.git

# Rename branch to main (if using older Git)
git branch -M main

# Verify remote
git remote -v
```

---

## Step 7: Push to GitHub

```bash
# Push to GitHub (first time)
git push -u origin main

# For subsequent pushes
git push origin main
```

---

## Step 8: Verify on GitHub

1. Go to your repository URL: `https://github.com/YOUR_USERNAME/student-management-system`
2. Verify all files are uploaded
3. Check README.md displays correctly

---

## Common Git Commands

```bash
# Check status
git status

# View differences
git diff
git diff --staged

# View commit history
git log
git log --oneline
git log --oneline --graph --all

# Create new branch
git checkout -b feature/new-feature

# Switch branch
git checkout main

# Merge branch
git merge feature/new-feature

# Pull latest changes
git pull origin main

# Push changes
git push origin main

# Create tag for release
git tag -a v1.0.0 -m "Release version 1.0.0"
git push origin v1.0.0

# Undo changes
git restore filename
git reset HEAD~1  # Undo last commit
git revert commit_hash  # Revert specific commit
```

---

## Workflow for Future Changes

```bash
# 1. Create feature branch
git checkout -b feature/new-feature

# 2. Make changes and test
# ... edit files ...

# 3. Stage changes
git add .

# 4. Commit with message
git commit -m "Add: Description of new feature"

# 5. Push to GitHub
git push origin feature/new-feature

# 6. Create Pull Request on GitHub
# - Go to repository
# - Click "New Pull Request"
# - Select your branch
# - Add title and description
# - Click "Create Pull Request"

# 7. Merge to main
# - After review, click "Merge Pull Request"
# - Or merge locally:
git checkout main
git pull origin main
git merge feature/new-feature
git push origin main

# 8. Delete feature branch
git branch -d feature/new-feature
git push origin --delete feature/new-feature
```

---

## GitHub Best Practices

### Branch Naming Convention
- Feature: `feature/feature-name`
- Bug fix: `bugfix/bug-name`
- Hotfix: `hotfix/issue-name`
- Release: `release/version-number`

### Commit Message Convention
```
[TYPE] Concise description

More detailed explanation if needed.

Types:
- feat: New feature
- fix: Bug fix
- refactor: Code refactoring
- docs: Documentation changes
- test: Test additions
- chore: Maintenance tasks
```

### Example Commits
```
feat: Add student search by name
fix: Fix database connection timeout
refactor: Optimize DAO query performance
docs: Update README with new features
test: Add unit tests for StudentDAO
chore: Update dependencies
```

---

## GitHub Portfolio Tips

### Profile Setup
1. Add profile picture
2. Write professional bio
3. Pin important repositories
4. Add links to deployed projects

### Repository Documentation
- ✅ Comprehensive README
- ✅ SETUP_GUIDE.md
- ✅ PROJECT_STRUCTURE.md
- ✅ Inline code comments
- ✅ LICENSE file
- ✅ Contributing guidelines

### Showcase
- Include screenshots
- Add usage examples
- Document features
- Show code quality

---

## Maintaining Your Repository

### Weekly
- Review pull requests
- Merge feature branches
- Keep dependencies updated
- Check for issues

### Monthly
- Create releases/tags
- Update documentation
- Review code quality
- Plan next features

### Quarterly
- Major version releases
- Major refactoring
- Performance optimization
- Security updates

---

## Troubleshooting

### Can't push to repository

```bash
# Error: permission denied
# Solution: Check SSH key or use HTTPS URL
git remote set-url origin https://github.com/username/repo.git

# Error: rejected (non-fast-forward)
# Solution: Pull first, then push
git pull origin main
git push origin main
```

### Accidentally committed to main

```bash
# Undo last commit but keep changes
git reset --soft HEAD~1
git status  # changes still there

# Create new branch and push
git checkout -b feature/new-feature
git commit -m "Proper commit message"
git push origin feature/new-feature
```

### Want to rewrite history

```bash
# Interactive rebase (be careful!)
git rebase -i HEAD~3

# Force push (ONLY if needed)
git push origin main --force-with-lease
```

---

## Resources

- [GitHub Documentation](https://docs.github.com/)
- [Git Cheat Sheet](https://github.github.com/training-kit/downloads/github-git-cheat-sheet.pdf)
- [Pro Git Book](https://git-scm.com/book/en/v2)
- [GitHub Learning Lab](https://github.skills/)

---

## Continuous Integration (Optional)

Add automated testing with GitHub Actions:

```yaml
# .github/workflows/java-ci.yml
name: Java CI

on: [push, pull_request]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 11
        uses: actions/setup-java@v2
        with:
          java-version: '11'
      - name: Compile
        run: javac -d bin src/com/studentmanagement/**/*.java
      - name: Run tests
        run: java -cp bin com.studentmanagement.StudentManagementApp
```

---

**Happy Git-ing! Your portfolio is now version controlled! 🚀**
