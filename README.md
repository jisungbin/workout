# workout 💪

개인용 운동 보조 안드로이드 앱!!

## 기술 스택

의도적으로 구식(Holo 시절) 스택으로 구성했다. Jetpack Compose·AndroidX·DI를 쓰지 않는다.

- **UI**: 순수 `android.view`/`android.widget` 프로그래매틱 구성 (XML 레이아웃 없음), 프레임워크 Holo 테마
- **Activity**: 플레인 `android.app.Activity` (AppCompat·ComponentActivity 아님)
- **상태/비동기**: 타입 기반 로컬 EventBus와 Android Handler
- **저장**: `SharedPreferences` (Room·SQLite 사용 안 함)
- **콘페티**: `SurfaceView` + 전용 렌더 스레드로 메인 스레드와 분리
- **DI 없음**, **ViewModel 없음** (상태는 화면 재구성 + prefs로 유지)

## 빌드 / 설치

```bash
./gradlew :app:installRelease
```

버전·SDK·서명 설정은 `gradle/libs.versions.toml`과 `app/build.gradle.kts` 참조.
