# Mầm Ơi! — Android

Prototype Android native dành cho học sinh lớp 1, đang được tổ chức theo danh mục/mạch bài tham khảo của bộ **Kết nối tri thức với cuộc sống** cho năm học 2026–2027. Nội dung cần được giáo viên và nguồn sách hợp pháp thẩm định lại trước khi phát hành.

## Tiếp tục dự án trên máy khác

Đọc theo thứ tự trước khi sửa source:

1. [PROJECT_HANDOFF.md](PROJECT_HANDOFF.md) — toàn bộ phần đã làm, chưa làm, trạng thái Git/build và skill bắt buộc.
2. [AUDIO_PRONUNCIATION_PLAN.md](AUDIO_PRONUNCIATION_PLAN.md) — nguồn âm, giấy phép và kiến trúc audio đề xuất.
3. [AGENTS.md](AGENTS.md) — quy tắc bắt buộc để agent kiểm tra/cài skill trước khi làm.
4. [design-system/m-m-i/MASTER.md](design-system/m-m-i/MASTER.md) — nguyên tắc UI/UX hiện tại.

## Công nghệ

- Kotlin
- Jetpack Compose + Material 3
- Android SDK 35, minSdk 26
- Android Text-to-Speech tiếng Việt
- Ngân hàng bài học và hoạt động hoàn toàn offline

## Những phần đã có

- Màn hình **Hôm nay** với một bài học ngắn khoảng 8–12 phút và một hành động chính rõ ràng.
- Mỗi bài đi theo ba chặng **Khám phá → Luyện tập → Vận dụng**: bé được nghe/nhìn nội dung trước, sau đó mới chọn đáp án và dùng điều vừa học.
- **Thư viện 297 bài, 891 thử thách** theo đúng thứ tự sách: Tiếng Việt, Toán, Tự nhiên và Xã hội, Đạo đức, Hoạt động trải nghiệm, Âm nhạc, Mĩ thuật và Giáo dục thể chất.
- Tiếng Việt có đủ 83 bài âm/vần ở tập một và 56 bài đọc ở tập hai; Toán có đủ 41 bài ở hai tập.
- Các môn nghệ thuật, trải nghiệm và thể chất kết hợp câu hỏi trên máy với nhiệm vụ thực hành ngoài màn hình; bài bơi luôn yêu cầu giáo viên hoặc người lớn giám sát.
- Đọc đúng âm, vần, từ hoặc câu hỏi bằng giọng nói tiếng Việt; phản hồi đúng có giải thích, phản hồi sai mời nghe lại và thử tiếp.
- Lưu bài đang học, tiến độ từng thử thách và tổng số bài đã hoàn thành ngay trên thiết bị; không cần tài khoản hay mạng.
- **Khu vườn tí hon** và hệ thống hạt nắng/huy hiệu.
- **Góc ba mẹ** hiển thị đúng hoạt động đã hoàn thành và gợi ý thực hành ngoài màn hình.
- Giao diện thích ứng cho điện thoại/tablet, chữ lớn hơn, vùng chạm 48dp và semantics cho trình đọc màn hình.

Các thử thách là nội dung mới do ứng dụng biên soạn theo mạch kiến thức và thứ tự bài; không sao chép nguyên văn bài tập hay ngữ liệu có bản quyền trong sách giáo khoa.

## Chạy dự án

Mở thư mục này bằng Android Studio, chờ Gradle đồng bộ rồi chạy cấu hình `app`.

Hoặc biên dịch bằng dòng lệnh:

```bash
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

APK debug được tạo tại:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Linh vật `Mầm` là tài sản minh họa nguyên bản được tạo riêng cho prototype và nằm tại `app/src/main/res/drawable-nodpi/mam_mascot.png`.

Bản tham chiếu ngôn ngữ thiết kế ban đầu được giữ riêng trong `design-reference-web/`; ứng dụng phát hành là Android native và không sử dụng WebView.

## Việc cần làm trước khi phát hành Google Play

Môi trường build hiện chỉ có Android SDK 35 nên prototype vẫn khóa ở `compileSdk/targetSdk 35` và Compose BOM `2024.12.01` để bảo đảm build được offline. Trước khi đưa lên Google Play, cần cài Android SDK 36 rồi nâng đồng bộ SDK, Android Gradle Plugin, Kotlin và Compose BOM; không nâng lẻ từng thư viện.
