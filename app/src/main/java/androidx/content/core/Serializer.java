package androidx.content.core;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001b\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\nR\u0014\u0010\r\u001a\u00028\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/core/Serializer;", "T", "", "Ljava/io/InputStream;", "p0", "ColorUtilsCompanion", "(Ljava/io/InputStream;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "p1", "", "(Ljava/lang/Object;Ljava/io/OutputStream;)Ljava/lang/Object;", "IsEnabledMessage", "()Ljava/lang/Object;", "FlutterError"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Serializer<T> {
    Object ColorUtilsCompanion(InputStream p0);

    Object ColorUtilsCompanion(T p0, OutputStream p1);

    T IsEnabledMessage();
}
