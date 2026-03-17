package br.com.xpinc.mobile.commons.documentfile.data;

import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import io.reactivex.Single;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;", "", "Lio/reactivex/Single;", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "p1", "Ljava/io/InputStream;", "p2", "p3", "Landroidx/documentfile/provider/DocumentFile;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;Landroid/net/Uri;)Lio/reactivex/Single;", "Ljava/io/File;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/io/InputStream;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DocumentFileRepository {
    Single<DocumentFile> ColorUtils(String p0, String p1, InputStream p2, Uri p3);

    Single<File> ColorUtilsCompanion(String p0, InputStream p1);

    Single<Uri> IsEnabledMessageCompanion();
}
