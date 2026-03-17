package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;", "dropdownItems", "", "isToSameOwnership", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;Z)V", "component1", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;", "component2", "()Z", "copy", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;", "getDropdownItems", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputBeneficiaryDataForm {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final DropdownItems dropdownItems;
    private final boolean isToSameOwnership;

    public InputBeneficiaryDataForm(DropdownItems dropdownItems, boolean z) {
        Intrinsics.checkNotNullParameter(dropdownItems, "");
        this.dropdownItems = dropdownItems;
        this.isToSameOwnership = z;
    }

    public final String toString() {
        int i = 2 % 2;
        DropdownItems dropdownItems = this.dropdownItems;
        boolean z = this.isToSameOwnership;
        StringBuilder sb = new StringBuilder("InputBeneficiaryDataForm(dropdownItems=");
        sb.append(dropdownItems);
        sb.append(", isToSameOwnership=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isToSameOwnership() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isToSameOwnership;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.dropdownItems.hashCode() >>> 114) - UByte$$ExternalSyntheticBackport0.m(this.isToSameOwnership) : (this.dropdownItems.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isToSameOwnership);
        int i3 = ColorUtils + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final DropdownItems getDropdownItems() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        DropdownItems dropdownItems = this.dropdownItems;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return dropdownItems;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 29;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof InputBeneficiaryDataForm)) {
            int i3 = ColorUtils + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        InputBeneficiaryDataForm inputBeneficiaryDataForm = (InputBeneficiaryDataForm) other;
        if (!Intrinsics.areEqual(this.dropdownItems, inputBeneficiaryDataForm.dropdownItems)) {
            int i5 = ColorUtils + 71;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (this.isToSameOwnership == inputBeneficiaryDataForm.isToSameOwnership) {
            return true;
        }
        int i6 = ColorUtils + 75;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final InputBeneficiaryDataForm copy(DropdownItems dropdownItems, boolean isToSameOwnership) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dropdownItems, "");
        InputBeneficiaryDataForm inputBeneficiaryDataForm = new InputBeneficiaryDataForm(dropdownItems, isToSameOwnership);
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 36 / 0;
        }
        return inputBeneficiaryDataForm;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isToSameOwnership;
        int i4 = i3 + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final DropdownItems component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DropdownItems dropdownItems = this.dropdownItems;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return dropdownItems;
    }

    public static /* synthetic */ InputBeneficiaryDataForm copy$default(InputBeneficiaryDataForm inputBeneficiaryDataForm, DropdownItems dropdownItems, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                DropdownItems dropdownItems2 = inputBeneficiaryDataForm.dropdownItems;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            dropdownItems = inputBeneficiaryDataForm.dropdownItems;
        }
        if ((i & 2) != 0) {
            z = inputBeneficiaryDataForm.isToSameOwnership;
        }
        return inputBeneficiaryDataForm.copy(dropdownItems, z);
    }
}
