# my rust lib

Version compatibility mapping (wgpu ↔ winit)

| wgpu version | matching winit | raw-window-handle | Notes                       |
|--------------|----------------|-------------------|-----------------------------|
| 0.17         | 0.27           | 0.5               | Pre–surface rewrite         |
| 0.18         | 0.28           | 0.5               | Transitional                |
| 0.19         | 0.29           | 0.6               | New surface traits required |
| 0.20         | 0.30           | 0.6               | New ApplicationHandler API  |
| 0.21–0.26    | 0.30.x         | 0.6               | Modern ecosystem            |


## build

`cargo ndk -t aarch64-linux-android  build`

`nm -D libmy_rust_lib.so | grep GameActivity_loadNativeCode`


[Maven Repo: games-activity](https://mvnrepository.com/artifact/androidx.games/games-activity)

## trouble-shooting

run nm command to list all dynamic symbols exported by .so   
```bash
nm -D target/aarch64-linux-android/debug/libmy_rust_lib.so | grep -i java
```

The command output should have `GameActivity_loadNativeCode` for:
- wgpu = "0.17.0"
- winit = "0.28.6"
- libs.games.activity: 1.1.0

```txt
                 U AAssetManager_fromJava
00000000002ce524 T Java_com_example_myapplication_MainActivity_helloFromRust
000000000090e7e4 T Java_com_google_androidgamesdk_GameActivity_loadNativeCode
```

The command output should have `GameActivity_initializeNativeCode` for:
- wgpu = "0.19.4"
- winit = "0.29.15"
- libs.games.activity: 2.0.2

```
                 U AAssetManager_fromJava
0000000000366b00 T Java_com_example_myapplication_MainActivity_helloFromRust
0000000000abf9d4 T Java_com_google_androidgamesdk_GameActivity_initializeNativeCode
```