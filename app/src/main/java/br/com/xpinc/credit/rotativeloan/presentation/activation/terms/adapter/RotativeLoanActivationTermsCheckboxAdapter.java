package br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter;

import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aB9\u0012\u0017\u0010\b\u001a\u0013\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0017\u0010\n\u001a\u0013\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u000f\u001a\u0013\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R%\u0010\u0016\u001a\u0013\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter$RotativeLoanActivationTermsCheckboxViewHolder;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "p0", "", "p1", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter$RotativeLoanActivationTermsCheckboxViewHolder;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter$RotativeLoanActivationTermsCheckboxViewHolder;I)V", "ColorUtils", "(Z)V", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "IsEnabledMessage", "I", "RotativeLoanActivationTermsCheckboxViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsCheckboxAdapter extends ListAdapter<RotativeLoanActivationTermsModel.Term, RotativeLoanActivationTermsCheckboxViewHolder> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Function1<String, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<Boolean, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int FlutterError;

    public static final /* synthetic */ void IsEnabledMessage(RotativeLoanActivationTermsCheckboxAdapter rotativeLoanActivationTermsCheckboxAdapter, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        rotativeLoanActivationTermsCheckboxAdapter.ColorUtils(z);
        int i4 = IsEnabledMessageCompanion + 99;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((RotativeLoanActivationTermsCheckboxViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 37;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanActivationTermsCheckboxViewHolder rotativeLoanActivationTermsCheckboxViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = IsEnabledMessageCompanion + 29;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return rotativeLoanActivationTermsCheckboxViewHolderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanActivationTermsCheckboxAdapter(Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12) {
        super(new ItemDiff());
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        this.ColorUtilsCompanion = function1;
        this.IsEnabledMessageCompanion = function12;
    }

    private static RotativeLoanActivationTermsCheckboxViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanActivationTermsCheckboxItemBinding rotativeLoanActivationTermsCheckboxItemBindingColorUtils = RotativeLoanActivationTermsCheckboxItemBinding.ColorUtils(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanActivationTermsCheckboxItemBindingColorUtils, "");
        RotativeLoanActivationTermsCheckboxViewHolder rotativeLoanActivationTermsCheckboxViewHolder = new RotativeLoanActivationTermsCheckboxViewHolder(rotativeLoanActivationTermsCheckboxItemBindingColorUtils);
        int i2 = IsEnabledMessageCompanion + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanActivationTermsCheckboxViewHolder;
        }
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter$onBindViewHolder$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        public final void IsEnabledMessageCompanion(boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                RotativeLoanActivationTermsCheckboxAdapter.IsEnabledMessage((RotativeLoanActivationTermsCheckboxAdapter) this.receiver, z);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            RotativeLoanActivationTermsCheckboxAdapter.IsEnabledMessage((RotativeLoanActivationTermsCheckboxAdapter) this.receiver, z);
            int i3 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Boolean bool) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(bool.booleanValue());
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return unit;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        AnonymousClass1(Object obj) {
            super(1, obj, RotativeLoanActivationTermsCheckboxAdapter.class, "counterCheckboxChecked", "counterCheckboxChecked(Z)V", 0);
        }
    }

    private void FlutterError(RotativeLoanActivationTermsCheckboxViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj, "");
        p0.FlutterError((RotativeLoanActivationTermsModel.Term) obj, this.ColorUtilsCompanion, new AnonymousClass1(this));
        int i2 = IsEnabledMessageCompanion + 3;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(boolean r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 1
            if (r5 == 0) goto L1a
            int r5 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter.ToggleMessageCompanion
            int r5 = r5 + 59
            int r2 = r5 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter.IsEnabledMessageCompanion = r2
            int r5 = r5 % r0
            if (r5 == 0) goto L16
            int r5 = r4.FlutterError
            r4.FlutterError = r5
            goto L1f
        L16:
            int r5 = r4.FlutterError
            int r5 = r5 + r1
            goto L1d
        L1a:
            int r5 = r4.FlutterError
            int r5 = r5 - r1
        L1d:
            r4.FlutterError = r5
        L1f:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r5 = r4.IsEnabledMessageCompanion
            int r2 = r4.FlutterError
            int r3 = r4.getItemCount()
            if (r2 != r3) goto L3a
            int r2 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter.ToggleMessageCompanion
            int r2 = r2 + 63
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            int r3 = r3 + 121
            int r2 = r3 % 128
            br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter.ToggleMessageCompanion = r2
            int r3 = r3 % r0
            goto L3b
        L3a:
            r1 = 0
        L3b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r5.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter.ColorUtils(boolean):void");
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u00072\u0017\u0010\r\u001a\u0013\u0012\t\u0012\u00070\f¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter$RotativeLoanActivationTermsCheckboxViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationTermsCheckboxItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationTermsCheckboxItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "p1", "", "p2", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanActivationTermsCheckboxItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanActivationTermsCheckboxViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final RotativeLoanActivationTermsCheckboxItemBinding FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanActivationTermsCheckboxViewHolder(RotativeLoanActivationTermsCheckboxItemBinding rotativeLoanActivationTermsCheckboxItemBinding) {
            super(rotativeLoanActivationTermsCheckboxItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsCheckboxItemBinding, "");
            this.FlutterError = rotativeLoanActivationTermsCheckboxItemBinding;
        }

        private static final void ColorUtilsCompanion(Function1 function1, RotativeLoanActivationTermsModel.Term term) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(term, "");
                function1.invoke(term.getHtml());
            } else {
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(term, "");
                function1.invoke(term.getHtml());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public final void FlutterError(final RotativeLoanActivationTermsModel.Term p0, final Function1<? super String, Unit> p1, final Function1<? super Boolean, Unit> p2) {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            RotativeLoanActivationTermsCheckboxItemBinding rotativeLoanActivationTermsCheckboxItemBinding = this.FlutterError;
            SomaTextView somaTextView = rotativeLoanActivationTermsCheckboxItemBinding.ColorUtilsCompanion;
            somaTextView.setText(p0.getLabel());
            p0.getHtml();
            TextPaint paint = somaTextView.getPaint();
            if (paint != null) {
                int i4 = FlutterError + 115;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    paint.setUnderlineText(true);
                } else {
                    paint.setUnderlineText(true);
                }
                int i5 = IsEnabledMessageCompanion + 53;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            somaTextView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter$RotativeLoanActivationTermsCheckboxViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 79;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    RotativeLoanActivationTermsCheckboxAdapter.RotativeLoanActivationTermsCheckboxViewHolder.IsEnabledMessageCompanion(p1, p0, view);
                    int i10 = ColorUtilsCompanion + 17;
                    IsEnabledMessage = i10 % 128;
                    if (i10 % 2 == 0) {
                        int i11 = 29 / 0;
                    }
                }
            });
            rotativeLoanActivationTermsCheckboxItemBinding.IsEnabledMessage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.adapter.RotativeLoanActivationTermsCheckboxAdapter$RotativeLoanActivationTermsCheckboxViewHolder$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i7 = 2 % 2;
                    int i8 = FlutterError + 1;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    RotativeLoanActivationTermsCheckboxAdapter.RotativeLoanActivationTermsCheckboxViewHolder.IsEnabledMessageCompanion(p2, z);
                    if (i9 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        }

        private static final void ColorUtils(Function1 function1, boolean z) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(Boolean.valueOf(z));
            int i4 = IsEnabledMessageCompanion + 5;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 74 / 0;
            }
        }

        private static /* synthetic */ void IsEnabledMessage(Function1 function1, RotativeLoanActivationTermsModel.Term term, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 != 0) {
                    ColorUtilsCompanion(function1, term);
                    Callback.onClick_exit();
                } else {
                    ColorUtilsCompanion(function1, term);
                    Callback.onClick_exit();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, boolean z) {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(function1, z);
            int i4 = IsEnabledMessageCompanion + 51;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, RotativeLoanActivationTermsModel.Term term, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(function1, term, view);
            int i4 = IsEnabledMessageCompanion + 15;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/adapter/RotativeLoanActivationTermsCheckboxAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "<init>", "()V", "p0", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;)Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanActivationTermsModel.Term> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanActivationTermsModel.Term term, RotativeLoanActivationTermsModel.Term term2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            RotativeLoanActivationTermsModel.Term term3 = term;
            RotativeLoanActivationTermsModel.Term term4 = term2;
            if (i2 % 2 != 0) {
                IsEnabledMessage(term3, term4);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean zIsEnabledMessage = IsEnabledMessage(term3, term4);
            int i3 = IsEnabledMessage + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return zIsEnabledMessage;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanActivationTermsModel.Term term, RotativeLoanActivationTermsModel.Term term2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(term, term2);
            if (i3 == 0) {
                int i4 = 85 / 0;
            }
            return zIsEnabledMessageCompanion;
        }

        private static boolean IsEnabledMessageCompanion(RotativeLoanActivationTermsModel.Term p0, RotativeLoanActivationTermsModel.Term p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.hashCode();
                p1.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean z = p0.hashCode() == p1.hashCode();
            int i3 = ColorUtils + 111;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }

        private static boolean IsEnabledMessage(RotativeLoanActivationTermsModel.Term p0, RotativeLoanActivationTermsModel.Term p1) {
            boolean zAreEqual;
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0, p1);
                int i3 = 98 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0, p1);
            }
            int i4 = ColorUtils + 51;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }
    }
}
