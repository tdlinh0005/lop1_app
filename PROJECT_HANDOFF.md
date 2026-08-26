# Mầm Ơi — Tài liệu bàn giao toàn bộ dự án

> Ảnh chụp trạng thái: 26/08/2026  
> Thư mục dự án hiện tại: `/home/linh/work/ungdung`  
> Mục tiêu: giúp người hoặc Codex agent trên máy mới hiểu toàn bộ dự án, phần đã làm, phần chưa làm và cách tiếp tục an toàn.

## 0. Đọc phần này trước

Trên máy mới, thực hiện đúng thứ tự:

1. Đọc hết file này.
2. Đọc [kế hoạch giọng đọc](AUDIO_PRONUNCIATION_PLAN.md).
3. Kiểm tra Git và không làm mất các thay đổi chưa commit.
4. Kiểm tra các skill/plugin bắt buộc trong mục 13.
5. Nếu thiếu skill phù hợp với công việc sắp làm, **cài skill trước, khởi động lại Codex nếu cần, đọc đầy đủ `SKILL.md`, sau đó mới sửa source**.
6. Chạy build/test hiện trạng trước khi thay đổi.
7. Không khẳng định nội dung đã được nhà xuất bản hoặc Bộ GDĐT phê duyệt nếu chưa có bước thẩm định độc lập.

Tài liệu chính thức về Codex skills: [Build skills — OpenAI Docs](https://developers.openai.com/codex/skills).

## 1. Tầm nhìn sản phẩm

**Mầm Ơi** là ứng dụng Android native cho học sinh vừa vào lớp 1. Mục tiêu trải nghiệm:

- Bài học ngắn khoảng 8–12 phút.
- Trẻ có thể tự thao tác sau khi phụ huynh chọn đúng bài.
- Giọng hướng dẫn tiếng Việt, chữ lớn, vùng chạm lớn và phản hồi nhẹ nhàng.
- Học qua nghe, nhìn, chạm và hoạt động ngoài màn hình.
- Hoạt động offline, không quảng cáo, không bắt buộc tài khoản.
- Nội dung bao phủ tám môn lớp 1, không chỉ Toán và Tiếng Việt.
- Không sao chép nguyên văn bài tập hoặc ngữ liệu có bản quyền trong sách giáo khoa.

Tên nhân vật đồng hành: **Mầm**.  
Tên gọi thân mật dành cho bé trong giao diện: **Bông**.

## 2. Quyết định sản phẩm đã thống nhất

### 2.1. Nền tảng

- Đây là app Android native, không phải web app.
- UI được viết bằng Kotlin và Jetpack Compose Material 3.
- Thư mục `design-reference-web/` chỉ là bản tham chiếu thiết kế ban đầu; app không dùng WebView.

### 2.2. Cấu trúc một bài học

Sau lần đánh giá lại UX, mọi bài được chuẩn hóa thành ba chặng:

```text
Khám phá → Luyện tập → Vận dụng
```

- **Khám phá:** dạy nội dung trước bằng chữ/hình lớn và giọng đọc; không bắt trẻ đoán trước khi được học.
- **Luyện tập:** trẻ nghe/nhìn rồi chọn đáp án.
- **Vận dụng:** dùng điều vừa học trong câu hỏi khác hoặc hoạt động thực tế.

Đây là thay đổi quan trọng nhất so với prototype đầu tiên, vốn giống một bộ câu hỏi có âm thanh.

### 2.3. Giọng đọc

Hiện app vẫn dùng Android `TextToSpeech`, nhưng đã sửa nội dung phát âm để đọc âm/vần thật thay vì chỉ đọc câu lệnh thao tác.

Quyết định dài hạn:

```text
Audio giáo viên đã duyệt
    → audio TTS chất lượng cao tạo sẵn
    → Android Text-to-Speech dự phòng
```

Chi tiết nguồn âm, giấy phép và kiến trúc nằm trong [AUDIO_PRONUNCIATION_PLAN.md](AUDIO_PRONUNCIATION_PLAN.md).

## 3. Nghiên cứu app tham khảo đã thực hiện

Đã đối chiếu các app giáo dục trẻ em hiện có, chỉ lấy nguyên tắc trải nghiệm, không sao chép giao diện:

| App | Điều được tham khảo |
|---|---|
| [Khan Academy Kids](https://play.google.com/store/apps/details?hl=en-US&id=org.khankids.android) | Nhân vật dẫn đường, học qua chơi, nhiều dạng hoạt động và thư viện truyện. |
| [Duolingo ABC](https://play.google.com/store/apps/details?hl=en-US&id=com.duolingo.literacy) | Bài ngắn, đa giác quan, phonics, tracing và tương tác như trò chơi. |
| [VMonkey](https://play.google.com/store/apps/details?hl=vi&id=com.earlystart.android.monkeyjunior.story.vn) | Tiếng Việt, giọng đọc, truyện, sách nói và trò chơi. |
| [Monkey Math](https://play.google.com/store/apps/details?hl=vi&id=com.earlystart.monkeymath) | Biến tiến trình Toán thành hành trình, có hoạt động chạm và chủ đề gần gũi. |
| [SplashLearn](https://play.google.com/store/apps/details?hl=en-US&id=com.splash.kids.education.learning.games.free.multiplication.reading.math.grade.app.splashmath) | Kế hoạch học hằng ngày, thưởng tiến độ và nội dung thích ứng theo cấp lớp. |
| [Lingokids](https://play.google.com/store/apps/details?hl=en-US&id=es.monkimun.lingokids) | Học qua trò chơi, bài hát, nghệ thuật, khoa học và kỹ năng xã hội. |

Kết luận áp dụng:

- Một bài cần có nhịp học rõ ràng, không phải ba câu trắc nghiệm nối tiếp.
- Nhân vật chỉ nên dẫn dắt ở điểm quan trọng, không che nội dung học.
- Phản hồi đúng phải giải thích ngắn; phản hồi sai phải cho nghe lại và thử tiếp.
- Trang Hôm nay chỉ nên có một hành động chính rõ ràng.

## 4. Công nghệ và phiên bản hiện tại

| Thành phần | Phiên bản/trạng thái |
|---|---|
| Ngôn ngữ | Kotlin 2.0.21 |
| Android Gradle Plugin | 8.7.3 |
| Gradle Wrapper | 8.9 |
| Java | JDK 17 |
| UI | Jetpack Compose + Material 3 |
| Compose BOM | `2024.12.01` |
| `compileSdk` | 35 |
| `targetSdk` | 35 |
| `minSdk` | 26 |
| Lưu dữ liệu | `SharedPreferences`, hoàn toàn cục bộ |
| Giọng đọc hiện tại | Android `TextToSpeech`, locale `vi-VN` |
| Mạng/backend | Chưa có; app hoạt động offline |
| Database | Chưa dùng Room/DataStore |
| Dependency injection | Chưa dùng Hilt/Koin |

Các file cấu hình chính:

- `build.gradle.kts`
- `app/build.gradle.kts`
- `settings.gradle.kts`
- `gradle/wrapper/gradle-wrapper.properties`

## 5. Cấu trúc source quan trọng

```text
app/src/main/java/vn/mamoi/app/
├── MainActivity.kt
├── model/
│   ├── LearningContent.kt       # Model bài học, môn, stage, tiến độ
│   ├── CurriculumContent.kt     # Tiếng Việt + Toán
│   └── ExtendedCurriculum.kt    # 6 môn còn lại
└── ui/
    ├── MamOiApp.kt              # Root state, điều hướng, SharedPreferences, TTS
    ├── Screens.kt               # Hôm nay, Thư viện, Khu vườn, Ba mẹ
    ├── LessonScreen.kt          # Luồng bài học ba chặng
    ├── MamIcon.kt               # Bộ icon vector viết bằng Compose Canvas
    └── theme/Theme.kt           # Màu và typography
```

Tài nguyên:

```text
app/src/main/res/drawable-nodpi/mam_mascot.png
assets/mam-mascot.png
design-reference-web/
design-system/m-m-i/MASTER.md
```

Tài liệu:

```text
README.md
PROJECT_HANDOFF.md
AUDIO_PRONUNCIATION_PLAN.md
```

## 6. Phần đã hoàn thành

### 6.1. Khung app Android native

- App Compose chạy từ `MainActivity`.
- Có bốn tab chính: Hôm nay, Thư viện, Khu vườn, Ba mẹ.
- Màn bài học toàn màn hình có nút quay lại và nghe lại.
- Có điều hướng nội bộ bằng state; chưa dùng Navigation Compose.
- Giao diện giới hạn chiều rộng trên tablet và có các Compose Preview.

### 6.2. Nội dung tám môn

Prototype hiện có **297 bài** và **891 chặng/hoạt động**:

| Môn | Số bài |
|---|---:|
| Tiếng Việt | 139 |
| Toán | 41 |
| Tự nhiên và Xã hội | 28 |
| Đạo đức | 30 |
| Hoạt động trải nghiệm | 21 |
| Âm nhạc | 8 |
| Mĩ thuật | 9 |
| Giáo dục thể chất | 21 |
| **Tổng** | **297** |

Mỗi bài hiện có ba `LessonStep`.

Tiếng Việt:

- Tập một có danh sách bài âm/vần và bài ôn tập.
- Tập hai có các chủ đề đọc và từ khóa.
- Có ánh xạ cách đọc như “âm bờ”, “âm cờ”, “âm ngờ”, “vần an”.
- Các nhóm chính tả `c/k`, `g/gh`, `ng/ngh` có lời đọc riêng.

Toán:

- Có số, đếm, so sánh, cộng/trừ, hình học, đo độ dài, thời gian và ôn tập.
- Chặng đầu của mỗi bài hiện là ví dụ được Mầm giải thích trước.

Sáu môn còn lại:

- Có chặng khám phá chủ đề.
- Có lựa chọn phù hợp/an toàn.
- Có nhiệm vụ ngoài màn hình.
- Các bài bơi nhắc phải có giáo viên hoặc người lớn giám sát.

### 6.3. Tiến độ và phần thưởng

- Mỗi chặng được đánh dấu bằng bitmask.
- Lưu bài đang chọn và tiến độ bằng `SharedPreferences`.
- Lưu tập ID bài đã hoàn thành.
- Khu vườn hiển thị số bông kiến thức.
- Có hạt nắng/huy hiệu và màn hoàn thành bài.
- Dữ liệu không đồng bộ giữa thiết bị.

### 6.4. Góc ba mẹ

- Hiển thị tổng bài đã xong.
- Hiển thị tiến độ bài hiện tại.
- Có thông tin bài/tập đang học.
- Chưa có PIN phụ huynh, báo cáo theo ngày hoặc thời lượng học.

### 6.5. Thiết kế và accessibility

- Màu, typography và component được gom trong theme.
- Vùng chạm quan trọng tối thiểu khoảng 48dp.
- Nút icon có mô tả truy cập.
- Icon điều hướng/hệ thống dùng `MamIcon` vector thay vì emoji.
- Trạng thái đúng/sai có icon, chữ và màu.
- Hỗ trợ cuộn ở điện thoại nhỏ/landscape.
- Có preview điện thoại nhỏ, font scale 1.3, landscape và tablet.
- Chưa có kiểm thử TalkBack thực tế.

### 6.6. Làm lại luồng bài học

Đã thêm:

- `LearningStage`: `Explore`, `Practice`, `Apply`.
- `StepPresentation`: `ListenAndLearn`, `Choice`.
- Màn chào bài học có tên bài, môn/tập và ba chặng.
- Chặng Khám phá tự đọc nội dung, hiển thị nội dung lớn và không yêu cầu chọn đáp án.
- Chặng Luyện tập nghe/chọn.
- Chặng Vận dụng nhận hạt nắng.
- Màn hoàn thành có nhân vật Mầm và ba hạt nắng.

### 6.7. Sửa phát âm hiện tại

Lỗi ban đầu: khi vào bài app chỉ đọc câu như “hãy chạm vào bài hôm nay”, chưa đọc âm/vần cần học.

Đã sửa:

- Lời chào bài đọc luôn nội dung thật của chặng Khám phá.
- Bài `B b` có lời đọc chứa “âm bờ”.
- Thẻ nghe/chọn che đáp án bằng UI loa thay vì hiện chữ cần tìm.
- Khi chọn đúng, app đọc cả lời giải thích.
- Khi sai, app mời nghe lại và thử thẻ khác.
- Tốc độ TTS giảm còn `0.82f`, pitch `1.02f`.
- Android TTS vẫn là giải pháp tạm thời.

### 6.8. Linh vật và visual

- Có asset linh vật Mầm nguyên bản trong source.
- App dùng linh vật ở hero, chặng Khám phá và màn chúc mừng.
- Một số câu hỏi vẫn dùng emoji như dữ liệu minh họa học tập; emoji không còn dùng làm icon hệ thống chính.

## 7. Trạng thái kiểm thử gần nhất

Lệnh đã chạy thành công:

```bash
./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug --rerun-tasks
```

Kết quả ngày 26/08/2026:

- Build: thành công.
- Unit test: 6 test, 0 failure, 0 error.
- Android Lint: 0 issue.
- APK debug: khoảng 11 MB.
- SHA-256 APK gần nhất:

```text
4ee202723d6178ad6364d60d8ceedaeb737998be1fbb15b51c2d81f4ae3e6053
```

APK:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Đã có test cho:

- Đủ tám môn và đúng số lượng bài.
- Mỗi bài có ba chặng, ba đáp án và một đáp án đúng.
- Thứ tự stage là Khám phá → Luyện tập → Vận dụng.
- Chặng đầu là `ListenAndLearn`.
- Tiến độ bitmask.
- Biên đầu/cuối của một số danh sách bài.
- Âm `a` và `b` có lời đọc mục tiêu.
- Nhãn ngày tiếng Việt.

## 8. Trạng thái Git — rất quan trọng

### 8.1. Commit hiện có

Nhánh hiện tại: `main`.

Chỉ có một commit:

```text
3173d8f feat: create grade 1 learning app curriculum
```

Commit này chứa prototype Android ban đầu, 297 bài, mascot, test và bản tham chiếu web.

### 8.2. Thay đổi chưa commit

Các thay đổi sau đang nằm trong working tree:

```text
M README.md
M app/src/debug/java/vn/mamoi/app/ui/MamOiPreviews.kt
M app/src/main/java/vn/mamoi/app/model/CurriculumContent.kt
M app/src/main/java/vn/mamoi/app/model/ExtendedCurriculum.kt
M app/src/main/java/vn/mamoi/app/model/LearningContent.kt
M app/src/main/java/vn/mamoi/app/ui/LessonScreen.kt
M app/src/main/java/vn/mamoi/app/ui/MamOiApp.kt
M app/src/main/java/vn/mamoi/app/ui/Screens.kt
M app/src/test/java/vn/mamoi/app/LearningContentTest.kt
?? AUDIO_PRONUNCIATION_PLAN.md
?? PROJECT_HANDOFF.md
?? AGENTS.md
?? design-system/
```

Danh sách trên có thể thay đổi sau khi file bàn giao này được tạo. Luôn chạy lại `git status`.

### 8.3. Git metadata đặc biệt trên máy hiện tại

Do môi trường cũ có thư mục `.git` không ghi được, metadata thật được tạo tại `.git-data` và `.git-data/` đang bị ignore.

Trên máy hiện tại dùng:

```bash
git --git-dir=.git-data --work-tree=. status
git --git-dir=.git-data --work-tree=. log --oneline
```

Repository chưa có remote.

Khuyến nghị trước khi chuyển máy:

1. Kiểm tra diff.
2. Commit toàn bộ thay đổi hợp lệ.
3. Thêm remote do chủ dự án cung cấp.
4. Push.
5. Clone bình thường trên máy mới để có `.git` chuẩn.

Nếu chỉ copy thư mục thủ công, phải copy cả `.git-data`; sau đó có thể tiếp tục dùng `--git-dir=.git-data --work-tree=.` hoặc chuyển nó thành `.git` trên máy mới khi chắc chắn không có `.git` khác.

Không chạy `git reset --hard` hoặc xóa working tree vì sẽ làm mất toàn bộ phần thiết kế lại chưa commit.

## 9. Phần mới ở mức nghiên cứu, chưa tích hợp

### 9.1. Audio chuẩn

Đã nghiên cứu nhưng **chưa tải hoặc tích hợp file audio nào**.

Đã tìm thấy:

- Lingua Libre/Wikimedia có hàng nghìn đoạn phát âm tiếng Việt; nhiều file CC0.
- Có file cho một số vần như `a`, `ai`, `am`, `an`, `ang`, `anh`.
- Wikimedia có mẫu sáu thanh điệu nhưng giấy phép từng file có thể là CC BY-SA/GFDL.
- Common Voice tiếng Việt là dữ liệu cộng đồng, không phù hợp làm giọng giáo viên chính.

Chưa làm:

- Chưa tạo `audio-source/manifest.csv`.
- Chưa tải audio Lingua Libre.
- Chưa nhờ giáo viên duyệt.
- Chưa thu âm giáo viên.
- Chưa tạo audio FPT/Google/Azure.
- Chưa thêm `audioId` vào model.
- Chưa xây `AudioRepository`.
- Chưa thêm Media3/MediaPlayer.
- Chưa có cache hoặc download lesson pack.

### 9.2. Thẩm định chương trình 2026–2027

Prototype ghi nhãn chương trình năm học 2026–2027 và bộ sách Kết nối tri thức. Tuy nhiên cần xem đây là **nội dung biên soạn thử dựa trên danh sách/mạch bài**, chưa phải bản số hóa được nhà xuất bản phê duyệt.

Trước khi phát hành phải:

- Đối chiếu với sách giáo khoa và sách giáo viên được mua/cấp quyền hợp pháp.
- Có giáo viên lớp 1 kiểm tra thứ tự, thuật ngữ, cách phát âm và độ khó.
- Kiểm tra lại danh sách bài của cả tám môn.
- Xác nhận không sao chép ngữ liệu hoặc hình ảnh có bản quyền.
- Không dùng cụm “đúng hoàn toàn theo sách” trong marketing nếu chưa có bằng chứng thẩm định.

## 10. Những phần chưa làm hoặc chưa đạt mức phát hành

### P0 — cần làm trước khi tiếp tục lớn

- [ ] Review diff hiện tại và commit phần thiết kế lại.
- [ ] Thêm remote và push để có bản sao an toàn.
- [ ] Chạy app trên emulator hoặc máy thật.
- [ ] Nghe thử TTS trên ít nhất hai thiết bị/engine tiếng Việt.
- [ ] Kiểm tra TalkBack, font lớn và landscape trên thiết bị thật.

Môi trường hiện tại không chạy được ADB daemon do giới hạn sandbox/WSL, nên chưa có kiểm thử tương tác thiết bị thực tế trong vòng sửa gần nhất.

### P1 — chất lượng giáo dục và audio

- [ ] Giáo viên thẩm định danh sách bài và toàn bộ âm/vần.
- [ ] Tạo manifest nguồn âm và giấy phép.
- [ ] Thu/tạo audio cho 10 bài thử nghiệm.
- [ ] Xây `AudioRepository`: local → cache → Android TTS.
- [ ] Kiểm tra không chồng âm và xử lý lifecycle audio.
- [ ] A/B test giọng với giáo viên, phụ huynh và trẻ.

### P1 — chất lượng nội dung

- [ ] Thay các hoạt động sinh tự động còn lặp lại bằng bài tập riêng cho từng bài.
- [ ] Bổ sung hoạt động kéo-thả, nối, tracing chữ/số và sắp xếp thứ tự.
- [ ] Bổ sung tranh minh họa nhất quán thay cho phần lớn emoji placeholder.
- [ ] Kiểm tra mọi câu sai/nhiễu có hợp lý, không gây hiểu lầm.
- [ ] Kiểm tra các hoạt động thể chất/an toàn với chuyên gia.

### P2 — kiến trúc app

- [ ] Tách business state khỏi root composable bằng ViewModel/StateFlow.
- [ ] Cân nhắc Navigation Compose.
- [ ] Chuyển preference sang DataStore; dùng Room nếu cần báo cáo chi tiết.
- [ ] Tạo profile cho nhiều bé nếu sản phẩm cần.
- [ ] Thêm cài đặt giọng, tốc độ và bật/tắt âm thanh.
- [ ] Thêm kiểm thử UI/instrumentation và screenshot regression.
- [ ] Tối ưu asset mascot 1.3 MB và tạo adaptive launcher icon đúng chuẩn.
- [ ] Thêm dark mode chỉ nếu thực sự cần cho trẻ; hiện theme chỉ có light mode.

### P3 — phát hành

- [ ] Nâng đồng bộ compileSdk/targetSdk/AGP/Kotlin/Compose theo yêu cầu Play tại thời điểm phát hành.
- [ ] Tạo signing config release và quản lý keystore an toàn.
- [ ] R8/minify, baseline profile và kiểm tra performance.
- [ ] Privacy policy, Play Families Policy và Data Safety.
- [ ] Kiểm tra accessibility, tablet/foldable và nhiều mật độ màn hình.
- [ ] Thiết kế store listing, screenshot và feature graphic.
- [ ] Internal testing/closed testing trước production.

## 11. Hạn chế kỹ thuật hiện tại

- Root composable đang giữ nhiều state và logic lưu trữ.
- Điều hướng dùng enum/state thủ công.
- Mỗi bài cố định ba chặng.
- Chặng Khám phá vẫn giữ ba option trong model dù UI không dùng option ở chặng này.
- Nội dung phần lớn nằm trực tiếp trong Kotlin source, chưa có CMS/JSON/database.
- Không có migration dữ liệu nếu schema tiến độ thay đổi.
- Không có analytics hoặc báo cáo thời gian học.
- Không có cơ chế khóa khu Ba mẹ.
- Android TTS có thể thay đổi giọng giữa thiết bị.
- Chưa có audio focus, interrupt/resume chuẩn cho file audio.
- Chưa có cơ chế reduced-motion riêng; animation Compose dựa vào cài đặt hệ thống.
- Mascot PNG dùng làm launcher icon, chưa phải adaptive icon chuyên nghiệp.

## 12. Cài môi trường trên máy mới

### 12.1. Công cụ

Cần có:

- Git.
- JDK 17.
- Android Studio.
- Android SDK Platform 35 và Build Tools tương thích.
- Node.js/npm nếu cài skill cộng đồng bằng `npx`.
- Codex CLI đã đăng nhập.

Sau khi clone:

```bash
cd /duong-dan/toi/ungdung
```

Nếu chưa có `local.properties`, tạo bằng Android Studio hoặc đặt:

```properties
sdk.dir=/duong/dan/toi/Android/Sdk
```

Kiểm tra:

```bash
java -version
./gradlew --version
./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

Mở project root trong Android Studio, không mở riêng thư mục `app`.

## 13. Skill và plugin bắt buộc trên máy mới

### 13.1. Quy tắc bắt buộc trước khi sửa source

Agent mới phải:

1. Chạy `codex plugin list`.
2. Kiểm tra `~/.agents/skills`.
3. So sánh với danh sách dưới đây.
4. Cài phần còn thiếu trước khi làm.
5. Mở phiên Codex mới nếu skill/plugin chưa xuất hiện.
6. Khi task khớp một skill, đọc đầy đủ file `SKILL.md` trước khi hành động.

Theo OpenAI Docs, skill local có thể nằm ở `$REPO_ROOT/.agents/skills`, `$HOME/.agents/skills`, `/etc/codex/skills`, hoặc được bundle sẵn trong Codex. Skill Installer có thể cài skill curated hoặc từ repository khác.

### 13.2. Plugin cần cài

```bash
# Quy trình brainstorming, lập kế hoạch, TDD, debug, review và verification
codex plugin add superpowers@openai-curated

# Bộ Android skills của Google
codex plugin marketplace add android/skills --ref main
codex plugin add android-skills@android-skills

# Kiểm thử Android Emulator, screenshot, UI tree, logcat và performance
codex plugin add test-android-apps@openai-curated
```

Trạng thái trên máy cũ:

| Plugin | Phiên bản snapshot | Trạng thái |
|---|---|---|
| `android-skills@android-skills` | `1.0.10` | installed, enabled |
| `superpowers@openai-curated` | `11c74d6b` | installed, enabled |
| `test-android-apps@openai-curated` | `11c74d6b` | installed, enabled |

`android-skills` hiện có 22 skill chuyên biệt, gồm adaptive Compose, testing setup, edge-to-edge, Android CLI, profiler, R8, Play policy, Navigation 3 và các lĩnh vực Android khác.

### 13.3. Skill cộng đồng cần cài

```bash
# Material Design 3 và Android Compose UI
npx --yes skills add wshobson/agents --skill mobile-android-design -g -y

# Mẫu state management và composable
npx --yes skills add TheBushidoCollective/han --skill android-jetpack-compose -g -y

# Mockup/art direction mobile bằng image generation
npx --yes skills add leonxlnx/taste-skill --skill imagegen-frontend-mobile -g -y

# Design system, màu, typography, UX, accessibility, Compose
npx --yes skills add nextlevelbuilder/ui-ux-pro-max-skill --skill ui-ux-pro-max -g -y

# Tìm skill mới khi xuất hiện nhu cầu chưa được bao phủ
npx --yes skills add vercel-labs/skills --skill find-skills -g -y
```

Vai trò:

| Skill | Khi bắt buộc dùng |
|---|---|
| `mobile-android-design` | Thiết kế/sửa giao diện Android, Material 3, accessibility, adaptive layout. |
| `android-jetpack-compose` | Viết/refactor composable, state, side effect, navigation Compose. |
| `ui-ux-pro-max` | Review UX, màu, typography, touch target, responsive và design system. |
| `imagegen-frontend-mobile` | Tạo mockup hình ảnh màn hình mobile; không sinh code. |
| `find-skills` | Tìm thêm skill khi task chưa có skill phù hợp. |

Lưu ý bảo mật:

- Skill cộng đồng chạy với quyền của agent; phải xem nguồn và thay đổi trước khi cập nhật.
- Khi cài `ui-ux-pro-max` ngày 26/08/2026, công cụ quét từng báo Gen `High Risk`, Socket `0 alerts`, Snyk `Low Risk`. Bản đã dùng chứa CSV và script Python cục bộ, nhưng máy mới vẫn phải tự đánh giá phiên bản mới nhất.
- Không chạy `npx skills update` tự động trước khi review diff.

### 13.4. System skill thường có sẵn

Các skill sau thường được bundle trong Codex/OpenAI; kiểm tra bằng `/skills` hoặc danh sách skill hiện tại:

- `skill-installer`
- `skill-creator`
- `imagegen`
- `openai-docs`

Không cần cài lại system skill nếu đã có. Nếu thiếu skill community, dùng `$skill-installer` hoặc lệnh nguồn GitHub đã ghi ở trên.

### 13.5. Kiểm tra sau cài

```bash
codex plugin list
ls ~/.agents/skills
npx --yes skills check
```

Nếu skill chưa xuất hiện, mở lại Codex. OpenAI Docs xác nhận Codex tự phát hiện thay đổi skill, nhưng đôi khi cần restart.

### 13.6. Skill có thể cần ở giai đoạn tiếp theo

Chưa cài mù. Khi bắt đầu task tương ứng, dùng `find-skills` để tìm, review bảo mật rồi mới cài:

- Android Media3/audio playback.
- Android architecture/MVVM/StateFlow.
- DataStore/Room migration.
- Android accessibility testing.
- Google Play release/policy.
- Audio processing/batch normalization.

Không cần Firebase, Supabase, Hilt hoặc backend skill ở giai đoạn offline hiện tại. Chỉ cài khi phạm vi sản phẩm thực sự thay đổi.

## 14. Design system hiện tại

Nguồn chuẩn: [design-system/m-m-i/MASTER.md](design-system/m-m-i/MASTER.md).

Nguyên tắc chính:

- Nền `Paper #FFF9EF`.
- Tiếng Việt dùng `Violet #6558D7`.
- Toán dùng `Coral #B5473C`.
- Các môn khám phá dùng `Mint #197D68`.
- Thành công dùng Mint, thử lại dùng Coral, phần thưởng dùng Sun.
- Bo góc 16–30dp, khoảng cách theo nhịp 4/8dp.
- Body text tối thiểu khoảng 16sp.
- Touch target Android tối thiểu 48dp.
- Emoji chỉ là dữ liệu minh họa bài học, không dùng làm icon hệ thống.

## 15. Luồng tiếp tục được đề xuất

### Phiên làm việc đầu tiên trên máy mới

1. Cài/kiểm tra skill.
2. Kiểm tra `git status` và đọc diff.
3. Chạy test/lint/build.
4. Chạy app trên emulator hoặc máy thật.
5. Chụp màn Hôm nay, màn chào bài, Khám phá, Luyện tập, Vận dụng và Hoàn thành.
6. Kiểm tra bài `A a`, `B b`, một bài Toán, một bài hoạt động và một bài bơi.
7. Sửa lỗi runtime/accessibility nếu có.
8. Commit bản thiết kế lại đã xác minh.

### Sau đó

1. Tạo audio manifest.
2. Làm 10 bài audio mẫu.
3. Giáo viên duyệt.
4. Tích hợp `AudioRepository`.
5. Test offline và audio lifecycle.
6. Mới mở rộng toàn bộ chương trình.

## 16. Prompt bàn giao gợi ý cho Codex trên máy mới

Có thể dùng nguyên văn:

```text
Hãy đọc toàn bộ PROJECT_HANDOFF.md, AUDIO_PRONUNCIATION_PLAN.md,
design-system/m-m-i/MASTER.md và AGENTS.md trước khi làm.

Trước tiên kiểm tra các plugin/skill bắt buộc. Nếu thiếu skill phù hợp với task,
hãy cài skill, khởi động lại nếu cần và đọc đầy đủ SKILL.md rồi mới sửa source.

Sau đó kiểm tra git status/diff, chạy unit test + lint + assemble, rồi chạy app
trên emulator hoặc máy thật. Không làm mất các thay đổi chưa commit. Hãy báo rõ
phần nào đã xác minh trên thiết bị và phần nào chỉ mới build tĩnh.
```

## 17. Tiêu chí không được quên

- Trẻ phải được dạy trước khi bị hỏi.
- Phát âm phải đọc nội dung thật, không chỉ đọc lệnh thao tác.
- Âm/vần cốt lõi cần giáo viên thẩm định.
- Không dùng tài sản từ sách/app/video khác nếu chưa có quyền.
- Không để API key trong APK hoặc Git.
- Không gọi nội dung là “đúng hoàn toàn theo sách” khi chưa có thẩm định.
- Không bỏ qua máy thật/emulator trước khi commit bản phát hành.
- Không bắt đầu task nếu skill bắt buộc còn thiếu.
