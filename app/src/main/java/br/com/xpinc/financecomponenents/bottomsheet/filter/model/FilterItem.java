package br.com.xpinc.financecomponenents.bottomsheet.filter.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u00020\f8'@'X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u00020\f8'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0013\u001a\u00020\f8'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "getValueWrapper", "()Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "valueWrapper", "", "getText", "()Ljava/lang/String;", "text", "", "isDefault", "()Z", "setDefault", "(Z)V", "isSelected", "setSelected", "isDatePicker", "setDatePicker"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FilterItem {
    public abstract String getText();

    public abstract StringFilterType getValueWrapper();

    public abstract boolean isDatePicker();

    public abstract boolean isDefault();

    public abstract boolean isSelected();

    public abstract void setDatePicker(boolean z);

    public abstract void setDefault(boolean z);

    public abstract void setSelected(boolean z);
}
