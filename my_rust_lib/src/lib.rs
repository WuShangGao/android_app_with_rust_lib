use jni::JNIEnv;
use jni::objects::JClass;
use jni::sys::jstring;

// Wrapped no_mangle in unsafe() for Rust 2024 compatibility
#[unsafe(no_mangle)]
pub extern "system" fn Java_com_example_myapplication_MainActivity_helloFromRust(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    let output = env.new_string("Hello from Rust! Have a good day!").unwrap();
    output.into_raw()
}
