package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.FunctionN;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0002\"\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/runtime/internal/ComposableLambdaNImpl;", "Landroidx/compose/runtime/internal/ComposableLambdaN;", "", "", "p0", "invoke", "([Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessage", "Ljava/lang/Object;", "FlutterError", "", "ColorUtilsCompanion", "I", "getArity", "()I", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/compose/runtime/RecomposeScope;", "Landroidx/compose/runtime/RecomposeScope;", "", "Ljava/util/List;", "", "WakelockPlusApi", "Z", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposableLambdaNImpl implements ComposableLambdaN {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<RecomposeScope> IsEnabledMessageCompanion;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private RecomposeScope IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Object FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean ToggleMessageCompanion;

    @Override // kotlin.jvm.functions.FunctionN
    public final Object invoke(final Object... p0) {
        int iIsEnabledMessageCompanion;
        RecomposeScope recomposeScope_BOUNDARY;
        final int length = p0.length - 2;
        for (int i = 1; i * 10 < length; i++) {
            length--;
        }
        Object obj = p0[length];
        Intrinsics.checkNotNull(obj, "");
        int i2 = 0;
        Object[] array = ArraysKt.slice(p0, RangesKt.until(0, p0.length - 1)).toArray(new Object[0]);
        Object obj2 = p0[p0.length - 1];
        Intrinsics.checkNotNull(obj2, "");
        int iIntValue = ((Integer) obj2).intValue();
        Composer composerFlutterError = ((Composer) obj).FlutterError(this.ColorUtils);
        if (this.ToggleMessageCompanion && (recomposeScope_BOUNDARY = composerFlutterError._BOUNDARY()) != null) {
            composerFlutterError.ColorUtils(recomposeScope_BOUNDARY);
            if (!ComposableLambdaKt.FlutterError(this.IsEnabledMessage, recomposeScope_BOUNDARY)) {
                List<RecomposeScope> list = this.IsEnabledMessageCompanion;
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    this.IsEnabledMessageCompanion = arrayList;
                    arrayList.add(recomposeScope_BOUNDARY);
                } else {
                    int size = list.size();
                    while (true) {
                        if (i2 < size) {
                            if (ComposableLambdaKt.FlutterError(list.get(i2), recomposeScope_BOUNDARY)) {
                                list.set(i2, recomposeScope_BOUNDARY);
                                break;
                            }
                            i2++;
                        } else {
                            list.add(recomposeScope_BOUNDARY);
                            break;
                        }
                    }
                }
            } else {
                this.IsEnabledMessage = recomposeScope_BOUNDARY;
            }
        }
        if (composerFlutterError.IsEnabledMessageCompanion(this)) {
            iIsEnabledMessageCompanion = ComposableLambdaKt.ColorUtilsCompanion(length);
        } else {
            iIsEnabledMessageCompanion = ComposableLambdaKt.IsEnabledMessageCompanion(length);
        }
        Object obj3 = this.FlutterError;
        Intrinsics.checkNotNull(obj3, "");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(array);
        spreadBuilder.add(Integer.valueOf(iIntValue | iIsEnabledMessageCompanion));
        Object objInvoke = ((FunctionN) obj3).invoke(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaNImpl.invoke.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    IsEnabledMessage(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer, int i3) {
                    Object[] array2 = ArraysKt.slice(p0, RangesKt.until(0, length)).toArray(new Object[0]);
                    Object obj4 = p0[length + 1];
                    Intrinsics.checkNotNull(obj4, "");
                    int iIsEnabledMessageCompanion2 = RecomposeScopeImplKt.IsEnabledMessageCompanion(((Integer) obj4).intValue());
                    int length2 = (p0.length - length) - 2;
                    Object[] objArr = new Object[length2];
                    for (int i4 = 0; i4 < length2; i4++) {
                        Object obj5 = p0[length + 2 + i4];
                        Intrinsics.checkNotNull(obj5, "");
                        objArr[i4] = Integer.valueOf(RecomposeScopeImplKt.IsEnabledMessageCompanion(((Integer) obj5).intValue()));
                    }
                    ComposableLambdaNImpl composableLambdaNImpl = this;
                    SpreadBuilder spreadBuilder2 = new SpreadBuilder(4);
                    spreadBuilder2.addSpread(array2);
                    spreadBuilder2.add(composer);
                    spreadBuilder2.add(Integer.valueOf(iIsEnabledMessageCompanion2 | 1));
                    spreadBuilder2.addSpread(objArr);
                    composableLambdaNImpl.invoke(spreadBuilder2.toArray(new Object[spreadBuilder2.size()]));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.FunctionN, kotlin.jvm.internal.FunctionBase
    /* JADX INFO: renamed from: getArity, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
