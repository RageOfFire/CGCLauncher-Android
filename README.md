<p align="center"><img src="app_pojavlauncher/src/main/assets/amethyst.png" width="160" alt="CGCLauncher"></p>

# CGCLauncher for Android

> Launcher Minecraft: Java Edition trên Android dành cho máy chủ **CrystalGemCraft** — phiên bản di động của [CGCLauncher](https://github.com/RageOfFire/CGCLauncher) trên Windows.

CGCLauncher Android là bản fork của [Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android) (kế thừa PojavLauncher), được tuỳ biến cho cộng đồng CrystalGemCraft.

## Khác biệt so với bản gốc

- Tên, icon và màu giao diện theo thương hiệu CrystalGemCraft.
- Tự thêm máy chủ **CrystalGemCraft** (`mc.crystalgemcraft.com`) vào danh sách Multiplayer ở lần chạy đầu tiên. Chỉ ghi một lần, nếu `servers.dat` đã tồn tại thì giữ nguyên danh sách của người chơi (giống bản Windows).
- Thư mục game mặc định: `games/CGCLauncher`.
- Đăng nhập Microsoft / chế độ ngoại tuyến, chọn phiên bản, Forge/Fabric... kế thừa từ Amethyst.

Địa chỉ máy chủ nằm trong `app_pojavlauncher/src/main/java/net/kdt/pojavlaunch/cgc/CgcServers.java`.

## Build

Yêu cầu: JDK 17+, Android SDK/NDK. Không clone vào đường dẫn có dấu cách.

```
git clone --recursive https://github.com/RageOfFire/CGCLauncher-Android.git
cd CGCLauncher-Android
bash scripts/languagelist_updater.sh
./gradlew :app_pojavlauncher:assembleDebug
```

APK nằm ở `app_pojavlauncher/build/outputs/apk/debug/`.

## Giấy phép

LGPL-3.0, xem `LICENSE`. Dự án không liên kết với Mojang, Microsoft hay Minecraft. Phải giữ nguyên credit bên dưới khi phân phối.

## Credits & Dependencies

* [Boardwalk](https://github.com/zhuowei/Boardwalk) (JVM Launcher): Unknown License/[Apache License 2.0](https://github.com/zhuowei/Boardwalk/blob/master/LICENSE) or GNU GPLv2.
* [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher): [GLGPL](https://github.com/PojavLauncherTeam/PojavLauncher/blob/v3_openjdk/LICENSE)
* Android Support Libraries: [Apache License 2.0](https://android.googlesource.com/platform/prebuilts/maven_repo/android/+/master/NOTICE.txt).
* [GL4ES](https://github.com/AngelAuraMC/gl4es): [MIT License](https://github.com/ptitSeb/gl4es/blob/master/LICENSE).
* [MobileGlues](https://github.com/MobileGL-Dev/MobileGlues): [LGPL-2.1 License](https://github.com/MobileGL-Dev/MobileGlues/blob/dev-es/LICENSE).
* [Krypton Wrapper](https://github.com/BZLZHH/NG-GL4ES): [MIT License](https://github.com/BZLZHH/NG-GL4ES/blob/main/LICENSE)
* [ANGLE](https://chromium.googlesource.com/angle/angle): [All Rights Reserved](app_pojavlauncher/src/main/assets/licenses/ANGLE_LICENSE).
* [OpenJDK](https://github.com/AngelAuraMC/openjdk-multiarch-jdk8u): [GNU GPLv2 License](https://openjdk.java.net/legal/gplv2+ce.html).
* [LWJGL3](https://github.com/AngelAuraMC/lwjgl3): [BSD-3 License](https://github.com/LWJGL/lwjgl3/blob/master/LICENSE.md).
* [LWJGLX](https://github.com/AngelAuraMC/lwjglx) (LWJGL2 API compatibility layer for LWJGL3): unknown license.
* [Mesa 3D Graphics Library](https://gitlab.freedesktop.org/mesa/mesa): [MIT License](https://docs.mesa3d.org/license.html).
* [bhook](https://github.com/bytedance/bhook) (Used for exit code trapping): [MIT license](https://github.com/bytedance/bhook/blob/main/LICENSE).
* [libepoxy](https://github.com/anholt/libepoxy): [MIT License](https://github.com/anholt/libepoxy/blob/master/COPYING).
* [virglrenderer](https://github.com/AngelAuraMC/virglrenderer): [MIT License](https://gitlab.freedesktop.org/virgl/virglrenderer/-/blob/master/COPYING).
* [OpenAL-Soft](https://github.com/kcat/openal-soft): [GNU GPLv2](app_pojavlauncher/src/main/assets/licenses/OPENAL-SOFT_GPL2)
  * [oboe](https://github.com/google/oboe): [Apache License 2.0](app_pojavlauncher/src/main/assets/licenses/OBOE_APACHE2).
  * [pfffft](https://bitbucket.org/jpommier/pffft/src/master/): [ARR](app_pojavlauncher/src/main/assets/licenses/PFFFT_LICENSE)
* [SDL3](https://github.com/libsdl-org/SDL): [zlib License](https://github.com/libsdl-org/SDL/blob/main/LICENSE.txt)
* [sdl2-compat](https://github.com/libsdl-org/sdl2-compat): [zlib License](https://github.com/libsdl-org/sdl2-compat/blob/main/LICENSE.txt)
* Thanks to [MCHeads](https://mc-heads.net) for providing Minecraft avatars.
