package com.wsr.cinterop.sample.lib

import com.wsr.cinterop.sample.lib.com_wsr_cinterop_sample_lib_sum
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned

@OptIn(ExperimentalForeignApi::class)
fun sum(values: FloatArray): Float = values.usePinned { pinned ->
    com_wsr_cinterop_sample_lib_sum(pinned.addressOf(0), values.size)!!
}
