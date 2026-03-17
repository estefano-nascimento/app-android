package br.com.xpinc.plugin.xpshareimage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import br.com.xpinc.plugin.xpshareimage.ShareResult;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/plugin/xpshareimage/ShareImageUseCaseImpl;", "Lbr/com/xpinc/plugin/xpshareimage/ShareImageUseCase;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Lbr/com/xpinc/plugin/xpshareimage/ShareResult;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)Lbr/com/xpinc/plugin/xpshareimage/ShareResult;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ShareImageUseCaseImpl implements ShareImageUseCase {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xpinc.plugin.xpshareimage.ShareImageUseCase
    public final ShareResult IsEnabledMessageCompanion(Context p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 == null) {
            return new ShareResult.Failure("INVALID_ARGUMENT", "context is null", null, 4, null);
        }
        if (StringsKt.isBlank(p1)) {
            return new ShareResult.Failure("INVALID_ARGUMENT", "Path is null or empty", null, 4, null);
        }
        File file = new File(p1);
        if (!file.exists()) {
            int i3 = ColorUtils + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            file = null;
        }
        if (file == null) {
            StringBuilder sb = new StringBuilder("FILE_NOT_FOUND. No image found at provided path: ");
            sb.append(p1);
            ShareResult.Failure failure = new ShareResult.Failure(sb.toString(), null, null, 6, null);
            int i5 = ColorUtils + 65;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 61 / 0;
            }
            return failure;
        }
        try {
            String packageName = p0.getPackageName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(packageName);
            sb2.append(".provider");
            Uri uriForFile = FileProvider.getUriForFile(p0, sb2.toString(), file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setDataAndType(uriForFile, p0.getContentResolver().getType(uriForFile));
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.addFlags(1);
            intent.addFlags(2);
            Intent intentCreateChooser = Intent.createChooser(intent, null);
            intentCreateChooser.addFlags(268435456);
            if (intentCreateChooser.resolveActivity(p0.getPackageManager()) == null) {
                return new ShareResult.Failure("NO_SHARE_HANDLER", "No apps can perform this action", null, 4, null);
            }
            p0.startActivity(intentCreateChooser);
            ShareResult.Success success = ShareResult.Success.INSTANCE;
            int i7 = ColorUtils + 63;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return success;
        } catch (ActivityNotFoundException e) {
            return new ShareResult.Failure("ACTIVITY_NOT_FOUND", e.getLocalizedMessage(), null, 4, null);
        } catch (IllegalArgumentException unused) {
            return new ShareResult.Failure("INVALID_FILE_TYPE", "Unsupported file format", null, 4, null);
        } catch (Exception unused2) {
            return new ShareResult.Failure("SHARING_FAILED", "Unknown error occurred", null, 4, null);
        }
    }
}
