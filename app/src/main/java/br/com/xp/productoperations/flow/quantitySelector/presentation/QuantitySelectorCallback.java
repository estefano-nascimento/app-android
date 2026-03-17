package br.com.xp.productoperations.flow.quantitySelector.presentation;

import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorCallback;", "", "", "p0", "", "p1", "", "IsEnabledMessage", "(Ljava/lang/Number;D)V", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "p2", "ColorUtilsCompanion", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuantitySelectorCallback {
    void ColorUtilsCompanion(boolean p0, double p1, ValuePickerListener p2);

    void IsEnabledMessage(Number p0, double p1);
}
