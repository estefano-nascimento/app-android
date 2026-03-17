package br.com.xpinc.mobile.soma.sheetaction;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00028\u00008\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "T", "", "entity", "<init>", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getEntity", "()Ljava/lang/Object;", "Menu", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData$Menu;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ActionViewData<T> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final T entity;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData$Menu;", "T", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "entity", "<init>", "(Ljava/lang/Object;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class Menu<T> extends ActionViewData<T> {
        public Menu(T t) {
            super(t, null);
        }
    }

    private ActionViewData(T t) {
        this.entity = t;
    }

    public final T getEntity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        T t = this.entity;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public /* synthetic */ ActionViewData(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }
}
