package br.com.xpinc.mobile.commons.session.wlobservablecache.data;

import android.content.SharedPreferences;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0019\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB;\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b¢\u0006\u0004\b\u0007\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/wlobservablecache/data/WLObservableCacheImpl;", "T", "Lbr/com/xpinc/mobile/commons/session/wlobservablecache/data/WLObservableCache;", "Landroid/content/SharedPreferences;", "p0", "", "p1", "<init>", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "Lio/reactivex/subjects/BehaviorSubject;", "p2", "", "Lbr/com/xpinc/mobile/commons/session/wlobservablecache/data/DataCacheChangeListener;", "p3", "(Landroid/content/SharedPreferences;Ljava/lang/String;Lio/reactivex/subjects/BehaviorSubject;Ljava/util/List;)V", "ColorUtils", "Landroid/content/SharedPreferences;", "FlutterError", "Lio/reactivex/subjects/BehaviorSubject;", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WLObservableCacheImpl<T> implements WLObservableCache<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SharedPreferences FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BehaviorSubject<T> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<DataCacheChangeListener<T>> ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public WLObservableCacheImpl(SharedPreferences sharedPreferences, String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(str, "");
        BehaviorSubject behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this(sharedPreferences, str, behaviorSubjectFlutterError, new ArrayList());
    }

    private WLObservableCacheImpl(SharedPreferences sharedPreferences, String str, BehaviorSubject<T> behaviorSubject, List<DataCacheChangeListener<T>> list) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = sharedPreferences;
        this.IsEnabledMessage = str;
        this.ColorUtils = behaviorSubject;
        this.ColorUtilsCompanion = list;
    }
}
