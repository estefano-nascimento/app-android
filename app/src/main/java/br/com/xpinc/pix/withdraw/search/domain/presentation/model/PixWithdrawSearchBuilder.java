package br.com.xpinc.pix.withdraw.search.domain.presentation.model;

import br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003R*\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u001d\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\"\u0010 \u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawSearchBuilder;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "listenValidation", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "buildSearchData", "()Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "validate", "", "value", "state", "Ljava/lang/String;", "getState", "()Ljava/lang/String;", "setState", "(Ljava/lang/String;)V", "isWithdrawChecked", "Z", "()Z", "setWithdrawChecked", "(Z)V", "isChangeChecked", "setChangeChecked", "city", "getCity", "setCity", SearchIntents.EXTRA_QUERY, "getQuery", "setQuery", "validationListener", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchBuilder {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private Function1<? super Boolean, Unit> validationListener;
    private String state = "";
    private boolean isWithdrawChecked = true;
    private boolean isChangeChecked = true;
    private String city = "";
    private String query = "";

    public final void setState(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.state = str;
        this.city = "";
        validate();
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setWithdrawChecked(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.isWithdrawChecked = z;
        validate();
        int i4 = IsEnabledMessage + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setChangeChecked(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.isChangeChecked = z;
            validate();
            int i3 = 6 / 0;
        } else {
            this.isChangeChecked = z;
            validate();
        }
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final PixWithdrawSearchData buildSearchData() {
        int i = 2 % 2;
        PixWithdrawSearchData pixWithdrawSearchData = new PixWithdrawSearchData(this.state, this.isChangeChecked, this.isWithdrawChecked, this.query, this.city);
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawSearchData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void validate() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.FlutterError
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L49
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1 = r5.validationListener
            if (r1 == 0) goto L48
            java.lang.String r2 = r5.state
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r3 = 0
            if (r2 == 0) goto L1e
            goto L38
        L1e:
            int r2 = br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.IsEnabledMessage
            int r2 = r2 + 21
            int r4 = r2 % 128
            br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.FlutterError = r4
            int r2 = r2 % r0
            r4 = 1
            if (r2 == 0) goto L2f
            boolean r2 = r5.isWithdrawChecked
            if (r2 != 0) goto L38
            goto L33
        L2f:
            boolean r2 = r5.isWithdrawChecked
            if (r2 != 0) goto L37
        L33:
            boolean r2 = r5.isChangeChecked
            if (r2 == 0) goto L38
        L37:
            r3 = r4
        L38:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r1.invoke(r2)
            int r1 = br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.IsEnabledMessage
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.FlutterError = r2
            int r1 = r1 % r0
        L48:
            return
        L49:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder.validate():void");
    }

    public final void setQuery(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.query = str;
        int i4 = FlutterError + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
    }

    public final void setCity(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.city = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void listenValidation(Function1<? super Boolean, Unit> listener) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        this.validationListener = listener;
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isWithdrawChecked() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isWithdrawChecked;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return z;
    }

    public final boolean isChangeChecked() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isChangeChecked;
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return z;
    }

    public final String getState() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.state;
            int i4 = 12 / 0;
        } else {
            str = this.state;
        }
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.query;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 85 / 0;
        }
        return str;
    }

    public final String getCity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.city;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return str;
    }
}
