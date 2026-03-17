package kotlinx.coroutines.selects;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0013\u0010\u0003\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u000b\u001a\u00020\n*\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u0010\u001a\u00020\n\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00010\u000e2\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f0\u0013R\b\u0012\u0004\u0012\u00028\u00000\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/selects/UnbiasedSelectImplementation;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/selects/SelectImplementation;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectClause0;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "p0", "", "ColorUtilsCompanion", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "", "Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class UnbiasedSelectImplementation<R> extends SelectImplementation<R> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<SelectImplementation<R>.ClauseData> IsEnabledMessage;

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public final void ColorUtilsCompanion(SelectClause0 selectClause0, Function1<? super Continuation<? super R>, ? extends Object> function1) {
        this.IsEnabledMessage.add(new SelectImplementation.ClauseData(selectClause0.getIsEnabledMessageCompanion(), selectClause0.ColorUtilsCompanion(), selectClause0.IsEnabledMessage(), SelectKt.WakelockPlusApiCompanion(), function1, selectClause0.ColorUtils()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public final <Q> void IsEnabledMessageCompanion(SelectClause1<? extends Q> selectClause1, Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        this.IsEnabledMessage.add(new SelectImplementation.ClauseData(selectClause1.getIsEnabledMessageCompanion(), selectClause1.ColorUtilsCompanion(), selectClause1.IsEnabledMessage(), null, function2, selectClause1.ColorUtils()));
    }

    static /* synthetic */ <R> Object ColorUtilsCompanion(UnbiasedSelectImplementation<R> unbiasedSelectImplementation, Continuation<? super R> continuation) {
        try {
            Collections.shuffle(((UnbiasedSelectImplementation) unbiasedSelectImplementation).IsEnabledMessage);
            Iterator<T> it = ((UnbiasedSelectImplementation) unbiasedSelectImplementation).IsEnabledMessage.iterator();
            while (it.hasNext()) {
                unbiasedSelectImplementation.IsEnabledMessageCompanion((SelectImplementation.ClauseData) it.next(), false);
            }
            ((UnbiasedSelectImplementation) unbiasedSelectImplementation).IsEnabledMessage.clear();
            return super.IsEnabledMessage((Continuation) continuation);
        } catch (Throwable th) {
            ((UnbiasedSelectImplementation) unbiasedSelectImplementation).IsEnabledMessage.clear();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation
    public final Object IsEnabledMessage(Continuation<? super R> continuation) {
        return ColorUtilsCompanion((UnbiasedSelectImplementation) this, (Continuation) continuation);
    }
}
