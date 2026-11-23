#[unsafe(no_mangle)]
pub extern "C" fn com_wsr_cinterop_sample_lib_sum(ptr: *const f32, size: i32) -> f32 {
    let value = unsafe { std::slice::from_raw_parts(ptr, size as usize) };
    value.iter().sum()
}
