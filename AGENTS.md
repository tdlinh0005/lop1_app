# Hướng dẫn bắt buộc cho agent làm việc với Mầm Ơi

## Bootstrap trước mọi thay đổi

1. Đọc hết `PROJECT_HANDOFF.md`.
2. Nếu làm audio/phát âm, đọc hết `AUDIO_PRONUNCIATION_PLAN.md`.
3. Nếu làm UI, đọc `design-system/m-m-i/MASTER.md`.
4. Chạy `git status` và xem diff; không làm mất thay đổi chưa commit.
5. Chạy test/lint/build hiện trạng trước khi sửa nếu môi trường cho phép.

## Skill gate

Trước khi thực hiện task, xác định skill/plugin phù hợp trong mục 13 của `PROJECT_HANDOFF.md`.

- Nếu skill đã có: đọc đầy đủ `SKILL.md` trước khi hành động.
- Nếu skill còn thiếu: cài skill/plugin, khởi động lại Codex nếu cần, xác nhận skill xuất hiện, đọc đầy đủ `SKILL.md`, sau đó mới làm.
- Không bỏ qua skill Android/UI/audio/testing chỉ để bắt đầu code nhanh hơn.
- Không cài skill cộng đồng chưa review nguồn và cảnh báo bảo mật.

Skill tối thiểu cho công việc Android/UI hiện tại:

- `android-skills@android-skills`
- `test-android-apps@openai-curated`
- `superpowers@openai-curated`
- `mobile-android-design`
- `android-jetpack-compose`
- `ui-ux-pro-max`
- `imagegen-frontend-mobile` khi tạo mockup/ảnh
- `find-skills` khi nhu cầu chưa được bộ hiện tại bao phủ

## Lệnh xác minh

```bash
./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

Phải báo rõ phần nào đã chạy trên emulator/máy thật và phần nào chỉ mới được build tĩnh.

## Ràng buộc nội dung

- Trẻ phải được học trước khi bị hỏi.
- Âm/vần phải đọc nội dung thật; không chỉ đọc câu hướng dẫn thao tác.
- Không sao chép ngữ liệu, audio hoặc hình ảnh có bản quyền từ sách/app/video khác.
- Không khẳng định nội dung đã được nhà xuất bản hoặc Bộ GDĐT phê duyệt khi chưa có bằng chứng.
- Mọi audio Internet phải có URL nguồn, giấy phép và trạng thái giáo viên thẩm định.
- Không đặt API key vào APK, source hoặc Git.
