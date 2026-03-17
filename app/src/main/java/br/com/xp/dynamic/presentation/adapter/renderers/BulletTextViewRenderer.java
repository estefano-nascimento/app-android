package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicBulletTextView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/BulletTextViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BulletTextViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/BulletTextViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/BulletTextViewHolder;", "", "positions", "setWrongInformation", "([I)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "getDynamicComponent", "()Lbr/com/xp/dynamic/domain/DynamicComponent;", "Ljava/util/ArrayList;", "holders", "Ljava/util/ArrayList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BulletTextViewRenderer extends ViewRenderer<BulletTextViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Context context;
    private final DynamicComponent dynamicComponent;
    private final ArrayList<BulletTextViewHolder> holders;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (BulletTextViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BulletTextViewHolder bulletTextViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        int i5 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bulletTextViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletTextViewRenderer(Context context, DynamicComponent dynamicComponent) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
        this.dynamicComponent = dynamicComponent;
        this.holders = new ArrayList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048 A[PHI: r3
      0x0048: PHI (r3v3 br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer) = 
      (r3v2 br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer)
      (r3v10 br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer)
     binds: [B:8:0x0042, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044 A[PHI: r3
      0x0044: PHI (r3v8 br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer) = 
      (r3v2 br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer)
      (r3v10 br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer)
     binds: [B:8:0x0042, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindView(br.com.xp.dynamic.data.model.SimpleVO r3, br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewHolder r4, boolean r5, int r6) {
        /*
            r2 = this;
            r6 = 2
            int r0 = r6 % r6
            int r0 = br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer.ColorUtilsCompanion
            int r0 = r0 + 97
            int r1 = r0 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer.IsEnabledMessage = r1
            int r0 = r0 % r6
            java.lang.String r1 = ""
            if (r0 != 0) goto L2d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            android.view.View r0 = r4.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            br.com.xp.dynamic.component.XPDynamicBulletTextView r0 = (br.com.xp.dynamic.component.XPDynamicBulletTextView) r0
            r0.setSimpleVO(r3)
            r3 = r2
            br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer r3 = (br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer) r3
            r0 = 55
            int r0 = r0 / 0
            r0 = 1
            if (r5 == r0) goto L44
            goto L48
        L2d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            android.view.View r0 = r4.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            br.com.xp.dynamic.component.XPDynamicBulletTextView r0 = (br.com.xp.dynamic.component.XPDynamicBulletTextView) r0
            r0.setSimpleVO(r3)
            r3 = r2
            br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer r3 = (br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer) r3
            if (r5 == 0) goto L48
        L44:
            r3.hide()
            goto L54
        L48:
            r3.show()
            int r3 = br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer.IsEnabledMessage
            int r3 = r3 + 87
            int r5 = r3 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer.ColorUtilsCompanion = r5
            int r3 = r3 % r6
        L54:
            java.util.ArrayList<br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewHolder> r3 = r2.holders
            r3.add(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer.bindView(br.com.xp.dynamic.data.model.SimpleVO, br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewHolder, boolean, int):void");
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final BulletTextViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        BulletTextViewHolder bulletTextViewHolder = new BulletTextViewHolder(new XPDynamicBulletTextView(this.context, null));
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return bulletTextViewHolder;
        }
        throw null;
    }

    public final void setWrongInformation(final int[] positions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(positions, "");
        final Ref.IntRef intRef = new Ref.IntRef();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        Observable<Long> observableObserveOn = Observable.timer(100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                Observable observable = (Observable) obj;
                if (i3 % 2 == 0) {
                    return BulletTextViewRenderer.$r8$lambda$CdiAJtWrEMsaz9gJDRmb8pip3Jk(observable);
                }
                BulletTextViewRenderer.$r8$lambda$CdiAJtWrEMsaz9gJDRmb8pip3Jk(observable);
                throw null;
            }
        };
        Observable<Long> observableRepeatWhen = observableObserveOn.repeatWhen(new Function() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSource$r8$lambda$pcvfgEHQXBQKtbbClHwfJe8RYdg = BulletTextViewRenderer.$r8$lambda$pcvfgEHQXBQKtbbClHwfJe8RYdg(function1, obj);
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return observableSource$r8$lambda$pcvfgEHQXBQKtbbClHwfJe8RYdg;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Ref.IntRef intRef2 = intRef;
                if (i4 == 0) {
                    return Boolean.valueOf(BulletTextViewRenderer.$r8$lambda$YinLoajKDkqmQqWsB9GHn95Xdx8(intRef2, this, (Long) obj));
                }
                Boolean.valueOf(BulletTextViewRenderer.$r8$lambda$YinLoajKDkqmQqWsB9GHn95Xdx8(intRef2, this, (Long) obj));
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<Long> observableTakeWhile = observableRepeatWhen.takeWhile(new Predicate() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    BulletTextViewRenderer.$r8$lambda$7O8xczkwzmigyQch7Tsp_ebWBgg(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                boolean z$r8$lambda$7O8xczkwzmigyQch7Tsp_ebWBgg = BulletTextViewRenderer.$r8$lambda$7O8xczkwzmigyQch7Tsp_ebWBgg(function12, obj);
                int i4 = ColorUtils + 117;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 16 / 0;
                }
                return z$r8$lambda$7O8xczkwzmigyQch7Tsp_ebWBgg;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    BulletTextViewRenderer.$r8$lambda$Elc_7Bslm40QhKCUG3S5ihJDmoU(this.f$0, intRef, positions, (Long) obj);
                    throw null;
                }
                Unit unit$r8$lambda$Elc_7Bslm40QhKCUG3S5ihJDmoU = BulletTextViewRenderer.$r8$lambda$Elc_7Bslm40QhKCUG3S5ihJDmoU(this.f$0, intRef, positions, (Long) obj);
                int i4 = ColorUtilsCompanion + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 83 / 0;
                }
                return unit$r8$lambda$Elc_7Bslm40QhKCUG3S5ihJDmoU;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableTakeWhile.doOnNext(new Consumer() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BulletTextViewRenderer$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BulletTextViewRenderer.$r8$lambda$Z46ACYe28H2O5dEh3geAuQbKnOg(function13, obj);
                int i5 = ColorUtils + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).subscribe());
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final ObservableSource setWrongInformation$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return observableSource;
    }

    private static final ObservableSource setWrongInformation$lambda$0(Observable observable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(observable, "");
            return observable.delay(200L, TimeUnit.MILLISECONDS);
        }
        Intrinsics.checkNotNullParameter(observable, "");
        observable.delay(200L, TimeUnit.MILLISECONDS);
        throw null;
    }

    private static final boolean setWrongInformation$lambda$3(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return zBooleanValue;
    }

    private static final boolean setWrongInformation$lambda$2(Ref.IntRef intRef, BulletTextViewRenderer bulletTextViewRenderer, Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(intRef, "");
            Intrinsics.checkNotNullParameter(bulletTextViewRenderer, "");
            Intrinsics.checkNotNullParameter(l, "");
            int i3 = intRef.element;
            bulletTextViewRenderer.holders.size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(bulletTextViewRenderer, "");
        Intrinsics.checkNotNullParameter(l, "");
        if (intRef.element >= bulletTextViewRenderer.holders.size()) {
            return false;
        }
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private static final void setWrongInformation$lambda$6(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit setWrongInformation$lambda$5(BulletTextViewRenderer bulletTextViewRenderer, Ref.IntRef intRef, int[] iArr, Long l) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bulletTextViewRenderer, "");
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        BulletTextViewHolder bulletTextViewHolder = bulletTextViewRenderer.holders.get(intRef.element);
        Intrinsics.checkNotNullExpressionValue(bulletTextViewHolder, "");
        BulletTextViewHolder bulletTextViewHolder2 = bulletTextViewHolder;
        int length = iArr.length;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                View view = bulletTextViewHolder2.getView();
                Intrinsics.checkNotNull(view, "");
                ((XPDynamicBulletTextView) view).setRightInformation();
                break;
            }
            int i5 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = iArr[i4];
                int i7 = intRef.element;
                throw null;
            }
            if (iArr[i4] == intRef.element) {
                int i8 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                View view2 = bulletTextViewHolder2.getView();
                Intrinsics.checkNotNull(view2, "");
                ((XPDynamicBulletTextView) view2).setWrongInformation();
                break;
            }
            i4++;
        }
        intRef.element++;
        return Unit.INSTANCE;
    }

    public final DynamicComponent getDynamicComponent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        DynamicComponent dynamicComponent = this.dynamicComponent;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return dynamicComponent;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource $r8$lambda$pcvfgEHQXBQKtbbClHwfJe8RYdg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            setWrongInformation$lambda$1(function1, obj);
            throw null;
        }
        ObservableSource wrongInformation$lambda$1 = setWrongInformation$lambda$1(function1, obj);
        int i3 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return wrongInformation$lambda$1;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$Z46ACYe28H2O5dEh3geAuQbKnOg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setWrongInformation$lambda$6(function1, obj);
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$YinLoajKDkqmQqWsB9GHn95Xdx8(Ref.IntRef intRef, BulletTextViewRenderer bulletTextViewRenderer, Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            setWrongInformation$lambda$2(intRef, bulletTextViewRenderer, l);
            obj.hashCode();
            throw null;
        }
        boolean wrongInformation$lambda$2 = setWrongInformation$lambda$2(intRef, bulletTextViewRenderer, l);
        int i3 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return wrongInformation$lambda$2;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$Elc_7Bslm40QhKCUG3S5ihJDmoU(BulletTextViewRenderer bulletTextViewRenderer, Ref.IntRef intRef, int[] iArr, Long l) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit wrongInformation$lambda$5 = setWrongInformation$lambda$5(bulletTextViewRenderer, intRef, iArr, l);
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return wrongInformation$lambda$5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource $r8$lambda$CdiAJtWrEMsaz9gJDRmb8pip3Jk(Observable observable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource wrongInformation$lambda$0 = setWrongInformation$lambda$0(observable);
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return wrongInformation$lambda$0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean $r8$lambda$7O8xczkwzmigyQch7Tsp_ebWBgg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean wrongInformation$lambda$3 = setWrongInformation$lambda$3(function1, obj);
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        int i5 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return wrongInformation$lambda$3;
    }
}
