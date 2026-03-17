package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJf\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u0014R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b3\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b5\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b6\u0010\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "", "id", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "title", "body", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "image", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", MessagingConstants.ContentCard.UIKeys.DISMISS_BTN, "<init>", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Ljava/lang/String;Ljava/util/List;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "component3", "component4", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "component5", "component6", "()Ljava/util/List;", "component7", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "copy", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Ljava/lang/String;Ljava/util/List;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplateType;", "getType", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplateType;", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getActionUrl", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "getBody", "Ljava/util/List;", "getButtons", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "getDismissBtn", "getId", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "getImage", "getTitle"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LargeImageTemplate implements AepUITemplate {
    public static final int $stable = 8;
    private final String actionUrl;
    private final AepText body;
    private final List<AepButton> buttons;
    private final AepIcon dismissBtn;
    private final String id;
    private final AepImage image;
    private final AepText title;

    public LargeImageTemplate(String str, AepText aepText, AepText aepText2, AepImage aepImage, String str2, List<AepButton> list, AepIcon aepIcon) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aepText, "");
        this.id = str;
        this.title = aepText;
        this.body = aepText2;
        this.image = aepImage;
        this.actionUrl = str2;
        this.buttons = list;
        this.dismissBtn = aepIcon;
    }

    public /* synthetic */ LargeImageTemplate(String str, AepText aepText, AepText aepText2, AepImage aepImage, String str2, List list, AepIcon aepIcon, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aepText, (i & 4) != 0 ? null : aepText2, (i & 8) != 0 ? null : aepImage, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : aepIcon);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate
    public final AepUITemplateType getType() {
        return AepUITemplateType.LARGE_IMAGE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LargeImageTemplate(id=");
        sb.append(this.id);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", actionUrl=");
        sb.append(this.actionUrl);
        sb.append(", buttons=");
        sb.append(this.buttons);
        sb.append(", dismissBtn=");
        sb.append(this.dismissBtn);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode();
        int iHashCode2 = this.title.hashCode();
        AepText aepText = this.body;
        int iHashCode3 = aepText == null ? 0 : aepText.hashCode();
        AepImage aepImage = this.image;
        int iHashCode4 = aepImage == null ? 0 : aepImage.hashCode();
        String str = this.actionUrl;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        List<AepButton> list = this.buttons;
        int iHashCode6 = list == null ? 0 : list.hashCode();
        AepIcon aepIcon = this.dismissBtn;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (aepIcon != null ? aepIcon.hashCode() : 0);
    }

    public final AepText getTitle() {
        return this.title;
    }

    public final AepImage getImage() {
        return this.image;
    }

    public final String getId() {
        return this.id;
    }

    public final AepIcon getDismissBtn() {
        return this.dismissBtn;
    }

    public final List<AepButton> getButtons() {
        return this.buttons;
    }

    public final AepText getBody() {
        return this.body;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LargeImageTemplate)) {
            return false;
        }
        LargeImageTemplate largeImageTemplate = (LargeImageTemplate) other;
        return Intrinsics.areEqual(this.id, largeImageTemplate.id) && Intrinsics.areEqual(this.title, largeImageTemplate.title) && Intrinsics.areEqual(this.body, largeImageTemplate.body) && Intrinsics.areEqual(this.image, largeImageTemplate.image) && Intrinsics.areEqual(this.actionUrl, largeImageTemplate.actionUrl) && Intrinsics.areEqual(this.buttons, largeImageTemplate.buttons) && Intrinsics.areEqual(this.dismissBtn, largeImageTemplate.dismissBtn);
    }

    public final LargeImageTemplate copy(String id, AepText title, AepText body, AepImage image, String actionUrl, List<AepButton> buttons, AepIcon dismissBtn) {
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        return new LargeImageTemplate(id, title, body, image, actionUrl, buttons, dismissBtn);
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AepIcon getDismissBtn() {
        return this.dismissBtn;
    }

    public final List<AepButton> component6() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AepImage getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AepText getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AepText getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LargeImageTemplate copy$default(LargeImageTemplate largeImageTemplate, String str, AepText aepText, AepText aepText2, AepImage aepImage, String str2, List list, AepIcon aepIcon, int i, Object obj) {
        if ((i & 1) != 0) {
            str = largeImageTemplate.id;
        }
        if ((i & 2) != 0) {
            aepText = largeImageTemplate.title;
        }
        AepText aepText3 = aepText;
        if ((i & 4) != 0) {
            aepText2 = largeImageTemplate.body;
        }
        AepText aepText4 = aepText2;
        if ((i & 8) != 0) {
            aepImage = largeImageTemplate.image;
        }
        AepImage aepImage2 = aepImage;
        if ((i & 16) != 0) {
            str2 = largeImageTemplate.actionUrl;
        }
        String str3 = str2;
        if ((i & 32) != 0) {
            list = largeImageTemplate.buttons;
        }
        List list2 = list;
        if ((i & 64) != 0) {
            aepIcon = largeImageTemplate.dismissBtn;
        }
        return largeImageTemplate.copy(str, aepText3, aepText4, aepImage2, str3, list2, aepIcon);
    }
}
