# RelayLabCommon

RelayLab各アプリ(LogRelay / PhotoRelay など)が共有する、最小限の共通Kotlinモジュール。

## 目的

LogRelayとPhotoRelayは「アプリ間の直接連携(ContentProvider等)は行わない」方針のもと、SAFの保存先フォルダを同じ場所に固定することでゆるやかに統合している。この統合が成立するには、両アプリが**同じday-boundary定義**でファイルを出力している必要があるため、その判定ロジックだけをこのモジュールに切り出している。

引き算の方針により、切り出す範囲はday-boundary計算の本体(`DateUtils.startOfLogicalDay`)のみに限定している。表示フォーマットなど各アプリ固有のロジックは、それぞれのアプリ側に残す。

## 使い方(取り込み側)

Android依存を持たない`kotlin("jvm")`モジュールとして、コンパイル済みライブラリではなくソースをgit submoduleとして取り込む想定。

```
git submodule add <このリポジトリのURL> common/relaylab-common
```

取り込み側の`settings.gradle.kts`:

```kotlin
include(":relaylab-common")
project(":relaylab-common").projectDir = file("common/relaylab-common")
```

取り込み側のアプリモジュールの`build.gradle.kts`:

```kotlin
implementation(project(":relaylab-common"))
```

このモジュール自身の`build.gradle.kts`はKotlin Gradle Pluginのバージョンを固定していない(取り込み先のバージョンをそのまま使う)。単独ビルド時のバージョンは`settings.gradle.kts`の`pluginManagement`で解決する。

## 更新履歴

- 2026-08-17: `DateUtils.startOfLogicalDay`を切り出し、モジュールを新規作成
