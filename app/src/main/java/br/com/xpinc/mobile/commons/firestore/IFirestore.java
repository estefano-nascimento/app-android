package br.com.xpinc.mobile.commons.firestore;

import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Flowable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H&¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "", "", "p0", "p1", "Lio/reactivex/Single;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Lcom/google/firebase/firestore/DocumentSnapshot;", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "p2", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IFirestore {
    Single<DocumentSnapshot> ColorUtils(String p0);

    Single<Boolean> FlutterError(String p0, String p1, Object p2);

    Flowable<DocumentSnapshot> IsEnabledMessage(String p0);

    Single<Boolean> IsEnabledMessage(String p0, Object p1);
}
