package br.com.xpinc.financecomponenents.recycler.home.transactions;

import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;", "", "Lio/reactivex/Observable;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "p0", "Lio/reactivex/disposables/CompositeDisposable;", "p1", "<init>", "(Lio/reactivex/Observable;Lio/reactivex/disposables/CompositeDisposable;)V", "FlutterError", "()Lio/reactivex/Observable;", "ColorUtilsCompanion", "()Lio/reactivex/disposables/CompositeDisposable;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lio/reactivex/Observable;", "ColorUtils", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LastTransactionsStateObservableWrapper {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final CompositeDisposable ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Observable<LastTransactionsState> ColorUtilsCompanion;

    public LastTransactionsStateObservableWrapper(Observable<LastTransactionsState> observable, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(observable, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.ColorUtilsCompanion = observable;
        this.ColorUtils = compositeDisposable;
    }

    public final String toString() {
        int i = 2 % 2;
        Observable<LastTransactionsState> observable = this.ColorUtilsCompanion;
        CompositeDisposable compositeDisposable = this.ColorUtils;
        StringBuilder sb = new StringBuilder("LastTransactionsStateObservableWrapper(ColorUtilsCompanion=");
        sb.append(observable);
        sb.append(", ColorUtils=");
        sb.append(compositeDisposable);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.ColorUtilsCompanion.hashCode() >>> 56) * this.ColorUtils.hashCode() : (this.ColorUtilsCompanion.hashCode() * 31) + this.ColorUtils.hashCode();
        int i3 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == p0) {
            int i5 = i3 + 25;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(p0 instanceof LastTransactionsStateObservableWrapper)) {
            return false;
        }
        LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapper = (LastTransactionsStateObservableWrapper) p0;
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, lastTransactionsStateObservableWrapper.ColorUtilsCompanion)) {
            if (Intrinsics.areEqual(this.ColorUtils, lastTransactionsStateObservableWrapper.ColorUtils)) {
                return true;
            }
            int i6 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = ColorUtilsCompanion + 19;
        int i9 = i8 % 128;
        IsEnabledMessage = i9;
        int i10 = i8 % 2;
        int i11 = i9 + 39;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final CompositeDisposable ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        CompositeDisposable compositeDisposable = this.ColorUtils;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return compositeDisposable;
    }

    public final Observable<LastTransactionsState> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Observable<LastTransactionsState> observable = this.ColorUtilsCompanion;
        int i4 = i3 + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return observable;
    }
}
