package rico.com.br.library.bull.socketsdk.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J|\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010-R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u0018\"\u0004\b4\u00105R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b6\u0010\u0018\"\u0004\b7\u00105R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00108\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010;R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\u001d\"\u0004\b>\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bA\u0010\u001f\"\u0004\bB\u0010CR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010*\u001a\u0004\bD\u0010\u0014\"\u0004\bE\u0010-R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010*\u001a\u0004\bF\u0010\u0014\"\u0004\bG\u0010-"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "", "", "brokerCode", "Lrico/com/br/library/bull/socketsdk/data/model/BookType;", "type", "", FirebaseAnalytics.Param.QUANTITY, FirebaseAnalytics.Param.PRICE, "", "updated", "Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;", "updateAction", "", "position", "orderId", "stockString", "<init>", "(Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/BookType;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lrico/com/br/library/bull/socketsdk/data/model/BookType;", "component3", "()Ljava/lang/Double;", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "()Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;", "component7", "()Ljava/lang/Integer;", "component8", "component9", "copy", "(Ljava/lang/String;Lrico/com/br/library/bull/socketsdk/data/model/BookType;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/OfferBookEntity;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBrokerCode", "setBrokerCode", "(Ljava/lang/String;)V", "Lrico/com/br/library/bull/socketsdk/data/model/BookType;", "getType", "setType", "(Lrico/com/br/library/bull/socketsdk/data/model/BookType;)V", "Ljava/lang/Double;", "getQuantity", "setQuantity", "(Ljava/lang/Double;)V", "getPrice", "setPrice", "Ljava/lang/Boolean;", "getUpdated", "setUpdated", "(Ljava/lang/Boolean;)V", "Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;", "getUpdateAction", "setUpdateAction", "(Lrico/com/br/library/bull/socketsdk/data/model/BookUpdateAction;)V", "Ljava/lang/Integer;", "getPosition", "setPosition", "(Ljava/lang/Integer;)V", "getOrderId", "setOrderId", "getStockString", "setStockString"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OfferBookEntity {
    private String brokerCode;
    private String orderId;
    private Integer position;
    private Double price;
    private Double quantity;
    private String stockString;
    private BookType type;
    private BookUpdateAction updateAction;
    private Boolean updated;

    public OfferBookEntity(String str, BookType bookType, Double d, Double d2, Boolean bool, BookUpdateAction bookUpdateAction, Integer num, String str2, String str3) {
        this.brokerCode = str;
        this.type = bookType;
        this.quantity = d;
        this.price = d2;
        this.updated = bool;
        this.updateAction = bookUpdateAction;
        this.position = num;
        this.orderId = str2;
        this.stockString = str3;
    }

    public /* synthetic */ OfferBookEntity(String str, BookType bookType, Double d, Double d2, Boolean bool, BookUpdateAction bookUpdateAction, Integer num, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bookType, (i & 4) != 0 ? null : d, (i & 8) != 0 ? null : d2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bookUpdateAction, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str2, (i & 256) == 0 ? str3 : null);
    }

    public final String toString() {
        String str = this.brokerCode;
        BookType bookType = this.type;
        Double d = this.quantity;
        Double d2 = this.price;
        Boolean bool = this.updated;
        BookUpdateAction bookUpdateAction = this.updateAction;
        Integer num = this.position;
        String str2 = this.orderId;
        String str3 = this.stockString;
        StringBuilder sb = new StringBuilder("OfferBookEntity(brokerCode=");
        sb.append(str);
        sb.append(", type=");
        sb.append(bookType);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", price=");
        sb.append(d2);
        sb.append(", updated=");
        sb.append(bool);
        sb.append(", updateAction=");
        sb.append(bookUpdateAction);
        sb.append(", position=");
        sb.append(num);
        sb.append(", orderId=");
        sb.append(str2);
        sb.append(", stockString=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public final void setUpdated(Boolean bool) {
        this.updated = bool;
    }

    public final void setUpdateAction(BookUpdateAction bookUpdateAction) {
        this.updateAction = bookUpdateAction;
    }

    public final void setType(BookType bookType) {
        this.type = bookType;
    }

    public final void setStockString(String str) {
        this.stockString = str;
    }

    public final void setQuantity(Double d) {
        this.quantity = d;
    }

    public final void setPrice(Double d) {
        this.price = d;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setBrokerCode(String str) {
        this.brokerCode = str;
    }

    public final int hashCode() {
        String str = this.brokerCode;
        int iHashCode = str == null ? 0 : str.hashCode();
        BookType bookType = this.type;
        int iHashCode2 = bookType == null ? 0 : bookType.hashCode();
        Double d = this.quantity;
        int iHashCode3 = d == null ? 0 : d.hashCode();
        Double d2 = this.price;
        int iHashCode4 = d2 == null ? 0 : d2.hashCode();
        Boolean bool = this.updated;
        int iHashCode5 = bool == null ? 0 : bool.hashCode();
        BookUpdateAction bookUpdateAction = this.updateAction;
        int iHashCode6 = bookUpdateAction == null ? 0 : bookUpdateAction.hashCode();
        Integer num = this.position;
        int iHashCode7 = num == null ? 0 : num.hashCode();
        String str2 = this.orderId;
        int iHashCode8 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.stockString;
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    public final Boolean getUpdated() {
        return this.updated;
    }

    public final BookUpdateAction getUpdateAction() {
        return this.updateAction;
    }

    public final BookType getType() {
        return this.type;
    }

    public final String getStockString() {
        return this.stockString;
    }

    public final Double getQuantity() {
        return this.quantity;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getBrokerCode() {
        return this.brokerCode;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferBookEntity)) {
            return false;
        }
        OfferBookEntity offerBookEntity = (OfferBookEntity) other;
        return Intrinsics.areEqual(this.brokerCode, offerBookEntity.brokerCode) && this.type == offerBookEntity.type && Intrinsics.areEqual((Object) this.quantity, (Object) offerBookEntity.quantity) && Intrinsics.areEqual((Object) this.price, (Object) offerBookEntity.price) && Intrinsics.areEqual(this.updated, offerBookEntity.updated) && this.updateAction == offerBookEntity.updateAction && Intrinsics.areEqual(this.position, offerBookEntity.position) && Intrinsics.areEqual(this.orderId, offerBookEntity.orderId) && Intrinsics.areEqual(this.stockString, offerBookEntity.stockString);
    }

    public final OfferBookEntity copy(String brokerCode, BookType type, Double quantity, Double price, Boolean updated, BookUpdateAction updateAction, Integer position, String orderId, String stockString) {
        return new OfferBookEntity(brokerCode, type, quantity, price, updated, updateAction, position, orderId, stockString);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStockString() {
        return this.stockString;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BookUpdateAction getUpdateAction() {
        return this.updateAction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getUpdated() {
        return this.updated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BookType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrokerCode() {
        return this.brokerCode;
    }

    public OfferBookEntity() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
