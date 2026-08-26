# Kế hoạch giọng đọc và phát âm cho Mầm Ơi

> Cập nhật: 26/08/2026  
> Mục đích: lưu lại kết quả nghiên cứu và kế hoạch triển khai để có thể tiếp tục công việc trên máy khác.

## 1. Mục tiêu

Mầm Ơi là app Android dành cho học sinh lớp 1. Phần âm thanh phải đáp ứng:

- Đọc đúng âm, vần, dấu thanh, tiếng và từ mẫu theo cách dạy học sinh lớp 1.
- Giọng rõ, chậm vừa phải, thân thiện và thống nhất trên mọi thiết bị.
- Bài học cơ bản hoạt động được khi không có mạng.
- Không phụ thuộc hoàn toàn vào bộ Text-to-Speech do người dùng cài trên điện thoại.
- Mọi file lấy từ Internet phải có nguồn và giấy phép tái sử dụng rõ ràng.

## 2. Kết luận chính

Không nên dùng Android Text-to-Speech làm giọng phát âm chính. Mỗi thiết bị có thể dùng một engine và một giọng khác nhau; chữ `b` có thể bị đọc thành “bê” thay vì âm “bờ”.

Phương án phù hợp nhất là mô hình lai:

```text
File giáo viên thu và đã thẩm định
        ↓ nếu không có
File TTS chất lượng cao đã tạo sẵn và lưu cục bộ
        ↓ nếu không có
Android Text-to-Speech làm dự phòng
```

Phân chia nội dung:

1. **Âm, vần, dấu thanh, tiếng mẫu:** ưu tiên giáo viên lớp 1 thu thật.
2. **Tên bài, câu hướng dẫn, lời động viên:** có thể tạo trước bằng FPT AI Voice Maker, Google Cloud TTS hoặc Azure Speech.
3. **Nội dung phát sinh động:** dùng Android TTS làm fallback.

## 3. Nguồn âm thanh mở đã tìm thấy

### 3.1. Lingua Libre trên Wikimedia Commons

- Kho có khoảng 2.749 đoạn phát âm tiếng Việt.
- Có nhiều file ngắn phù hợp để khảo sát như `a`, `ai`, `am`, `an`, `ang`, `anh` và nhiều từ tiếng Việt.
- Nhiều file của người đọc Jessica Nguyen được phát hành theo CC0.
- Người đọc được ghi là cộng tác viên; chưa có bằng chứng xác nhận là giáo viên lớp 1.
- Chỉ dùng sau khi một giáo viên nghe và duyệt nội dung.

Nguồn:

- [Kho phát âm tiếng Việt Lingua Libre](https://commons.wikimedia.org/wiki/Category:Lingua_Libre_pronunciation-vie)
- [Ví dụ file Lingua Libre có giấy phép CC0](https://en.wiktionary.org/wiki/File%3ALL-Q9199_%28vie%29-Jessica_Nguyen_%28Pamputt%29-%C3%A0.wav)
- [Ví dụ một file khác có thông tin người đọc và CC0](https://commons.wikimedia.org/wiki/File%3ALL-Q9199_%28vie%29-Jessica_Nguyen_%28Pamputt%29-V%C3%AD_d%E1%BB%A5.wav)

Lưu ý:

- Kiểm tra giấy phép trên trang mô tả của **từng file**, không suy luận giấy phép của toàn bộ kho.
- CC0 cho phép sao chép, chỉnh sửa, phân phối và sử dụng thương mại.
- Dù CC0 không bắt buộc ghi công, dự án vẫn nên lưu tên nguồn, người đọc và URL để truy vết.

### 3.2. Các mẫu thanh điệu tiếng Việt trên Wikimedia

Kho hiện có các mẫu:

- Thanh ngang.
- Thanh huyền.
- Thanh sắc.
- Thanh hỏi.
- Thanh ngã.
- Thanh nặng.

Nguồn:

- [Kho thanh điệu tiếng Việt](https://commons.wikimedia.org/wiki/Category:Vietnamese_tones)
- [Ví dụ file thanh huyền](https://commons.wikimedia.org/wiki/File%3AVi_huyen_tone.ogg)
- [Ví dụ file thanh ngã](https://commons.wikimedia.org/wiki/File%3AVi_nga_tone.ogg)

Các file mẫu này thường dùng CC BY-SA/GFDL thay vì CC0. Nếu sử dụng cần:

- Ghi công đúng tác giả và nguồn.
- Liên kết tới giấy phép.
- Ghi rõ có chỉnh sửa hay không.
- Kiểm tra nghĩa vụ chia sẻ tương tự trước khi đóng gói vào ứng dụng.

Nếu chưa rà soát kỹ điều kiện giấy phép, không đưa các file này vào bản phát hành.

### 3.3. Mozilla Common Voice tiếng Việt

- Có hàng nghìn đoạn ghi âm tiếng Việt của cộng đồng.
- Dữ liệu được phát hành theo CC0 ở các phiên bản đã kiểm tra.
- Nội dung chủ yếu là câu đọc phục vụ huấn luyện/đánh giá nhận dạng giọng nói.
- Người đọc đa dạng, không được xác nhận là giáo viên và không thống nhất chất giọng.
- Không phù hợp làm bộ âm/vần chính cho học sinh lớp 1.

Nguồn:

- [Danh sách bộ dữ liệu Common Voice](https://commonvoice.mozilla.org/en/datasets)
- [Common Voice Scripted Speech tiếng Việt](https://dev.datacollective.mozillafoundation.org/datasets/cmflnn484oaiy1nwkq2dp76ig)

Chỉ nên dùng Common Voice cho nghiên cứu, thử nghiệm nhận dạng giọng nói hoặc đối chiếu phát âm; không nên trộn nhiều người đọc vào luồng học chính.

### 3.4. Học liệu nhà xuất bản, ứng dụng khác và YouTube

Đã tìm kiếm học liệu Tiếng Việt lớp 1 và video giáo viên trên Internet nhưng chưa tìm thấy một bộ đáp ứng đồng thời:

- Đầy đủ chương trình âm/vần lớp 1.
- Xác nhận rõ người đọc là giáo viên tiểu học.
- Có giấy phép mở cho phép đóng gói lại trong ứng dụng thương mại.

Nguyên tắc:

- Có thể dùng để nghe tham khảo và lập kịch bản thu mới.
- Không tải âm thanh từ YouTube, sách điện tử, app khác hoặc học liệu của nhà xuất bản để đưa vào app nếu chưa có văn bản cho phép.
- Việc nội dung có thể nghe miễn phí không đồng nghĩa với quyền sao chép và phân phối lại.

## 4. Các dịch vụ TTS tiếng Việt nên thử

### 4.1. FPT AI Voice Maker

Phù hợp nhất để thử cho câu hướng dẫn tiếng Việt:

- Có nhiều giọng Bắc, Trung và Nam.
- Có nhiều mức tốc độ.
- Hỗ trợ MP3/WAV, khoảng nghỉ và từ điển phát âm.
- Có thể tạo file trước rồi đóng gói vào app, không cần gọi API khi bé đang học.

Giọng nên A/B test:

- `banmai`: nữ miền Bắc.
- `thuminh`: nữ miền Bắc.
- Có thể thử thêm giọng miền Trung/Nam nếu sản phẩm muốn hỗ trợ vùng giọng.
- Tốc độ thử ban đầu: `-1`; không giảm quá chậm làm mất tự nhiên.

Nguồn:

- [Tổng quan FPT AI Voice Maker](https://docs.fpt.ai/docs/vi/speech/documentation/voice-maker/)
- [FPT Text-to-Speech API](https://docs.fpt.ai/docs/vi/speech/api/text-to-speech.html)
- [Bảng giá tham khảo](https://docs.fpt.ai/docs/vi/speech/documentation/tts-pricing/)

### 4.2. Google Cloud Text-to-Speech

- Có nhiều giọng `vi-VN`, bao gồm Standard, WaveNet, Neural2 và Chirp 3 HD.
- Phù hợp với câu kể chuyện, lời giới thiệu và lời động viên.
- Âm/vần riêng lẻ vẫn phải được giáo viên thẩm định.

Nguồn:

- [Danh sách giọng Google Cloud TTS](https://cloud.google.com/text-to-speech/docs/voices)
- [Bảng giá Google Cloud TTS](https://cloud.google.com/text-to-speech/pricing/)

### 4.3. Microsoft Azure Speech

Các giọng tiếng Việt đã xác nhận:

- `vi-VN-HoaiMyNeural` — nữ.
- `vi-VN-NamMinhNeural` — nam.

Nguồn:

- [Ngôn ngữ và giọng được Azure Speech hỗ trợ](https://learn.microsoft.com/en-us/azure/ai-services/Speech-Service/language-support)

## 5. Kiến trúc âm thanh đề xuất cho Android

### 5.1. Cấu trúc dữ liệu

Bổ sung vào mỗi bước học:

```kotlin
data class LessonStep(
    // Các trường hiện có...
    val audioId: String? = null,
    val slowAudioId: String? = null,
)
```

Ví dụ định danh:

```text
phonics/am_a_normal
phonics/am_a_slow
phonics/am_bo_normal
phonics/van_an_normal
lesson/tv1_002_intro
feedback/correct_01
feedback/try_again_01
```

### 5.2. Thứ tự tìm nguồn âm

`AudioRepository` nên thực hiện:

```text
1. Tìm file đã đóng gói trong res/raw hoặc assets/audio.
2. Tìm file đã tải và cache hợp lệ trên thiết bị.
3. Nếu không có, gọi Android Text-to-Speech.
4. Nếu cả ba không dùng được, hiển thị trạng thái không có giọng đọc.
```

Không nhúng API key của FPT, Google hoặc Azure trực tiếp vào APK. Việc tạo audio nên chạy:

- Trong script build nội bộ.
- Trên backend riêng.
- Hoặc thực hiện thủ công qua Voice Maker rồi kiểm duyệt trước khi thêm vào source.

### 5.3. Cấu trúc thư mục gợi ý

```text
app/src/main/res/raw/
  phonics_am_a_normal.m4a
  phonics_am_a_slow.m4a
  phonics_am_bo_normal.m4a
  phonics_van_an_normal.m4a
  lesson_tv1_002_intro.m4a
  feedback_correct_01.m4a

audio-source/
  manifest.csv
  recording-scripts/
  original-wav/
  licenses/
```

`original-wav/` có thể không đưa vào APK nhưng nên lưu trong kho tài sản hoặc nơi sao lưu riêng.

### 5.4. Định dạng

- File gốc khi thu: WAV mono, 44.1 kHz hoặc 48 kHz, không nén.
- File đưa vào app: M4A/AAC mono khoảng 48–64 kbps hoặc định dạng khác đã kiểm tra trên minSdk 26.
- Cắt khoảng lặng dư ở đầu/cuối nhưng không cắt mất phụ âm bật hơi hoặc âm cuối.
- Chuẩn hóa âm lượng giữa các file.
- Không thêm nhạc nền vào file phát âm âm/vần.

## 6. Kịch bản cần giáo viên thu

Mỗi mục quan trọng nên có hai phiên bản:

1. Đọc chậm để bé quan sát và bắt chước.
2. Đọc tự nhiên để bé nhận biết trong lời nói bình thường.

Nhóm cần thu:

- Nguyên âm và chữ cái.
- Phụ âm đơn và phụ âm ghép.
- Toàn bộ vần theo thứ tự chương trình hiện có trong app.
- Sáu thanh điệu.
- Tiếng/từ mẫu để nghe âm trong ngữ cảnh.
- Các cặp dễ lẫn: `l/n`, `ch/tr`, `s/x`, `r/d/gi`, `c/k`, `g/gh`, `ng/ngh`.

Lưu ý chuyên môn:

- Không dùng tên chữ thay cho âm khi bài đang dạy âm.
- Ví dụ: phải phân biệt tên chữ “bê” với âm “bờ”.
- Không thêm nguyên âm đệm quá mạnh vào phụ âm nếu làm sai mục tiêu nhận diện âm.
- Người thu cần thống nhất cách đọc trước khi bắt đầu cả bộ.
- Nên có ít nhất một giáo viên lớp 1 khác nghe kiểm tra độc lập.

## 7. Bảng kiểm nguồn âm

Tạo `audio-source/manifest.csv` theo mẫu:

```csv
audio_id,text,source_url,speaker,region,license,teacher_verified,status,notes
phonics_am_a_normal,a,,,,,false,missing,
phonics_van_an_normal,an,https://commons.wikimedia.org/...,Jessica Nguyen,,CC0,false,candidate,Can giao vien tham dinh
```

Ý nghĩa trạng thái:

- `missing`: chưa có file.
- `candidate`: đã tìm thấy nhưng chưa thẩm định.
- `approved`: giáo viên đã duyệt.
- `rejected`: phát âm, chất lượng hoặc giấy phép không đạt.
- `record`: cần thu mới.

## 8. Checklist pháp lý và chất lượng

Trước khi đưa một file vào app:

- [ ] Có URL nguồn gốc.
- [ ] Có tên người đọc/tác giả nếu nguồn cung cấp.
- [ ] Có bản sao hoặc ảnh chụp thông tin giấy phép.
- [ ] Giấy phép cho phép mục đích sử dụng dự kiến.
- [ ] Đã ghi yêu cầu attribution/share-alike nếu có.
- [ ] Không lấy từ YouTube, app hay sách điện tử khi chưa được phép.
- [ ] Giáo viên lớp 1 đã nghe và duyệt.
- [ ] Không có tiếng ồn, méo tiếng hoặc khoảng lặng bất thường.
- [ ] Cách đọc khớp mục tiêu bài học: tên chữ, âm hay vần.
- [ ] Âm lượng đồng đều với các file khác.

## 9. Thứ tự công việc đề xuất

1. Trích xuất danh sách tất cả âm/vần từ `CurriculumContent.kt`.
2. Tạo `audio-source/manifest.csv` với một dòng cho mỗi nội dung.
3. Đối chiếu tự động với Lingua Libre/Wikimedia.
4. Gắn trạng thái `candidate` cho file có giấy phép rõ ràng.
5. Nhờ giáo viên duyệt 10 bài đầu tiên.
6. Thu mới những âm quan trọng không đạt.
7. Tạo audio TTS cho lời hướng dẫn của 10 bài thử nghiệm.
8. Xây dựng `AudioRepository` và cơ chế local → cache → Android TTS.
9. A/B test với trẻ và giáo viên trước khi sản xuất toàn bộ 297 bài.
10. Sau khi thống nhất giọng, xử lý hàng loạt và cập nhật manifest.

## 10. Tiêu chí cho bản thử nghiệm 10 bài đầu

- Vào bài phát đúng nội dung đang học, không chỉ đọc lệnh thao tác.
- Nút nghe lại phát tức thì và không chồng âm.
- Có bản đọc chậm cho âm/vần.
- Hoạt động hoàn toàn khi tắt mạng.
- Giọng và âm lượng đồng nhất giữa các bài.
- Android TTS chỉ chạy khi file cục bộ thật sự bị thiếu.
- Giáo viên xác nhận từng file bằng manifest.

## 11. Ghi chú khi chuyển sang máy khác

Sau khi clone/copy dự án:

1. Đọc file này trước.
2. Kiểm tra source Android tại `app/src/main/java/vn/mamoi/app/`.
3. Giữ file audio gốc và giấy phép đi cùng `audio-source/`.
4. Không đưa khóa API vào Git hoặc APK.
5. Chạy kiểm tra sau mỗi đợt tích hợp:

```bash
./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

APK debug được tạo tại:

```text
app/build/outputs/apk/debug/app-debug.apk
```
