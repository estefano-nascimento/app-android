package br.com.xpinc.financeui.bankcontacts.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0000HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00028\u00008\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactsBaseResponse;", "T", "", "result", "<init>", "(Ljava/lang/Object;)V", "component1", "()Ljava/lang/Object;", "copy", "(Ljava/lang/Object;)Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactsBaseResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankContactsBaseResponse<T> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final T result;

    public BankContactsBaseResponse(T t) {
        this.result = t;
    }

    public final String toString() {
        int i = 2 % 2;
        T t = this.result;
        StringBuilder sb = new StringBuilder("BankContactsBaseResponse(result=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r2 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0 = 3 / 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        r3 = r1.hashCode();
        r1 = br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.ColorUtils + 9;
        br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 27;
        br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.ColorUtils = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.ColorUtils
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.FlutterError = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L17
            T r1 = r5.result
            r4 = 70
            int r4 = r4 / r3
            if (r1 != 0) goto L28
            goto L1b
        L17:
            T r1 = r5.result
            if (r1 != 0) goto L28
        L1b:
            int r2 = r2 + 27
            int r1 = r2 % 128
            br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.ColorUtils = r1
            int r2 = r2 % r0
            if (r2 == 0) goto L35
            r0 = 3
            int r0 = r0 / 4
            goto L35
        L28:
            int r3 = r1.hashCode()
            int r1 = br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.ColorUtils
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.FlutterError = r2
            int r1 = r1 % r0
        L35:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse.hashCode():int");
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        T t = this.result;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return t;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankContactsBaseResponse)) {
            int i4 = ColorUtils + 19;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.result, ((BankContactsBaseResponse) other).result)) {
            return true;
        }
        int i6 = ColorUtils + 17;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final BankContactsBaseResponse<T> copy(T result) {
        int i = 2 % 2;
        BankContactsBaseResponse<T> bankContactsBaseResponse = new BankContactsBaseResponse<>(result);
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContactsBaseResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final T component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        T t = this.result;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return t;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankContactsBaseResponse copy$default(BankContactsBaseResponse bankContactsBaseResponse, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            obj = bankContactsBaseResponse.result;
        }
        BankContactsBaseResponse bankContactsBaseResponseCopy = bankContactsBaseResponse.copy(obj);
        int i8 = ColorUtils + 73;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            return bankContactsBaseResponseCopy;
        }
        throw null;
    }
}
