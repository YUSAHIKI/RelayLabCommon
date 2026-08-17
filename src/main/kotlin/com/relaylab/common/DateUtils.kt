package com.relaylab.common

import java.util.Calendar

/**
 * RelayLab各アプリ(LogRelay/PhotoRelayなど)が共有するday-boundary判定ロジック。
 * SAFフォルダ共有による緩やかな統合が成立するには、各アプリが同じ「1日の区切り」定義で
 * ファイルを出力している必要があるため、この部分だけを共通モジュールとして切り出している。
 *
 * 引き算の方針により、切り出す範囲はday-boundary計算の本体のみに限定している。
 * 表示フォーマットなど各アプリ固有のロジックは、それぞれのアプリ側に残す。
 */
object DateUtils {

    /**
     * 「1日の区切り時刻」を考慮した論理的な1日の開始時刻を求める。
     * 例：dayStartHour=4 の場合、深夜2時の記録は「前日の続き」として扱われる。
     * 深夜に振り返りをする人向けの配慮。dayStartHour=0なら通常の日付境界と同じ結果になる。
     */
    fun startOfLogicalDay(epochMillis: Long, dayStartHour: Int): Long {
        val cal = Calendar.getInstance().apply { timeInMillis = epochMillis }
        cal.add(Calendar.HOUR_OF_DAY, -dayStartHour)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        cal.add(Calendar.HOUR_OF_DAY, dayStartHour)
        return cal.timeInMillis
    }
}
