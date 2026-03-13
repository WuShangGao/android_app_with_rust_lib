use jni::JNIEnv;
use jni::objects::JClass;
use jni::sys::jstring;

use winit::event_loop::EventLoop;
#[cfg(target_os = "android")]

use winit::platform::android::activity::AndroidApp;

mod app;


#[allow(dead_code)]
#[cfg(target_os = "android")]
#[unsafe(no_mangle)]
fn android_main(app: AndroidApp) {
    use winit::event_loop::EventLoopBuilder;
    use winit::platform::android::EventLoopBuilderExtAndroid;
    use log::LevelFilter;

    android_logger::init_once(android_logger::Config::default().with_max_level(LevelFilter::Trace));

    let event_loop: EventLoop<AndroidApp> = EventLoopBuilder::with_user_event()
        .with_android_app(app)
        .build()
        .expect("Failed to build Android event loop");
    app::run(event_loop);
}

#[allow(dead_code)]
fn main() {
    let event_loop = EventLoop::new();
    app::run(event_loop.unwrap());
}


// Wrapped no_mangle in unsafe() for Rust 2024 compatibility
#[unsafe(no_mangle)]
pub extern "system" fn Java_com_example_myapplication_MainActivity_helloFromRust(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    let output = env.new_string("Hello from Rust! Have a good day!").unwrap();
    output.into_raw()
}
