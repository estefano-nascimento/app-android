package com.samsung.android.sdk.samsungpay.v2.payment.sheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetControl;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class SpinnerControl extends SheetControl implements Parcelable {
    public static final Parcelable.Creator<SpinnerControl> CREATOR = new Parcelable.Creator<SpinnerControl>() { // from class: com.samsung.android.sdk.samsungpay.v2.payment.sheet.SpinnerControl.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpinnerControl createFromParcel(Parcel parcel) {
            parcel.readParcelable(SheetControl.Controltype.class.getClassLoader());
            return new SpinnerControl(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpinnerControl[] newArray(int i) {
            return new SpinnerControl[i];
        }
    };
    private static final String TAG = "SpinnerControl";
    private List<SheetItem> items;
    private String selectedItemId;
    private SheetUpdatedListener sheetUpdatedListener;

    @Override // com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetControl, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SpinnerControl(String str, String str2, SheetItemType sheetItemType) {
        super(SheetControl.Controltype.SPINNER);
        this.items = new ArrayList();
        setControlId(str);
        if (str2 == null) {
            throw new NullPointerException("SpinnerControl : You must set title.");
        }
        if (sheetItemType != SheetItemType.SHIPPING_METHOD_SPINNER && sheetItemType != SheetItemType.INSTALLMENT_SPINNER) {
            throw new IllegalArgumentException("SpinnerControl : sheetItemType must be either SHIPPING_METHOD_SPINNER or INSTALLMENT_SPINNER.");
        }
        this.items.add(new SheetItem.Builder().setId("").setTitle(str2).setSheetItemType(sheetItemType).build());
    }

    protected SpinnerControl(Parcel parcel) {
        super(parcel);
        this.items = new ArrayList();
        this.items = parcel.createTypedArrayList(SheetItem.CREATOR);
        this.selectedItemId = parcel.readString();
        setControltype(SheetControl.Controltype.SPINNER);
    }

    @Override // com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetControl, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.items);
        parcel.writeString(this.selectedItemId);
    }

    public String getTitle() {
        return this.items.get(0).getTitle();
    }

    public void setTitle(String str) {
        this.items.set(0, new SheetItem.Builder().setId("").setTitle(str).setSheetItemType(this.items.get(0).getSheetItemType()).build());
    }

    public void setSelectedItemId(String str) {
        if (!existItem(str)) {
            throw new IllegalArgumentException("setSelectedItemId : There is no item associated with the ID.");
        }
        this.selectedItemId = str;
    }

    public void addItem(String str, String str2) {
        addItem(this.items.size() - 1, str, str2);
    }

    public void addItem(int i, String str, String str2) {
        if (existItem(str)) {
            throw new IllegalArgumentException("addItem : same ID is used.");
        }
        if (i < 0 || i > this.items.size() - 1) {
            throw new IllegalArgumentException("addItem : location is abnormal.");
        }
        this.items.add(i + 1, new SheetItem.Builder().setId(str).setSValue(str2).build());
    }

    public void removeItem(String str) {
        int index = getIndex(1, str);
        if (index < 0) {
            throw new IllegalArgumentException("removeItem : There is no item associated with the ID.");
        }
        this.items.remove(index);
    }

    public void updateItem(String str, String str2) {
        int index = getIndex(1, str);
        if (index >= 0) {
            this.items.set(index, new SheetItem.Builder().setId(str).setSValue(str2).build());
            return;
        }
        throw new IllegalArgumentException("updateItem : There is no item associated with the ID.");
    }

    public boolean existItem(String str) {
        return getIndex(1, str) >= 0;
    }

    private int getIndex(int i, String str) {
        while (i < this.items.size()) {
            if (str.equals(this.items.get(i).getId())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public void setSheetUpdatedListener(SheetUpdatedListener sheetUpdatedListener) {
        this.sheetUpdatedListener = sheetUpdatedListener;
    }

    public SheetUpdatedListener getSheetUpdatedListener() {
        return this.sheetUpdatedListener;
    }

    public String getSelectedItemId() {
        return this.selectedItemId;
    }

    public List<SheetItem> getItems() {
        return this.items;
    }
}
