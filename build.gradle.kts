// バージョンはここでは指定しない。
// - 単独ビルド時: settings.gradle.ktsのpluginManagement.pluginsで解決される
// - LogRelay/PhotoRelayのサブプロジェクトとして取り込まれた場合: 取り込み先のルートビルドが
//   解決するKotlin Gradle Pluginのバージョンをそのまま使う(現状LogRelayは1.9.24、PhotoRelayは
//   2.0.21で異なるため、ここでバージョンを固定すると取り込み先とのバージョン衝突を起こす)
plugins {
    id("org.jetbrains.kotlin.jvm")
}

group = "com.relaylab"
version = "1.0.0"

// repositories{} はここでは宣言しない。取り込み先(LogRelay)のsettings.gradle.ktsが
// dependencyResolutionManagement.repositoriesMode = FAIL_ON_PROJECT_REPOS を設定しており、
// サブプロジェクト側でrepositoriesを宣言するとビルドが失敗するため。
// 単独ビルド時のrepositoriesはこのモジュール自身のsettings.gradle.kts側で解決する。

dependencies {
    testImplementation(kotlin("test-junit"))
}
