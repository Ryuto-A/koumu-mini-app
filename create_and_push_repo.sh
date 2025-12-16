#!/bin/bash

# 🚨 入力チェック
if [ -z "$1" ]; then
  echo "❌ リポジトリ名を指定してください。"
  echo "使い方: ./create_and_push_repo.sh <リポジトリ名> [--private]"
  exit 1
fi

REPO_NAME=$1
VISIBILITY=${2:---public}  # デフォルトは public（--private を指定可）

# 🚀 Git初期化とコミット
echo "📁 Git初期化中..."
git init -b main
git add .
git commit -m "初回コミット"

# 🌐 GitHub上にリポジトリを作成＆push
echo "🌍 GitHubリポジトリ作成中（$VISIBILITY）..."
gh repo create "$REPO_NAME" $VISIBILITY --source=. --remote=origin --push

echo "🎉 完了！ https://github.com/<あなたのGitHubユーザー名>/$REPO_NAME"
