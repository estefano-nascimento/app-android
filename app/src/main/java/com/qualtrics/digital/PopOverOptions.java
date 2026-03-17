package com.qualtrics.digital;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes10.dex */
class PopOverOptions implements Cloneable {
    Buttons Buttons;
    DescriptionTextOptions Description;
    SizeAndStyle SizeAndStyle;
    TitleTextOptions Title;

    @SerializedName("ThemeOverriddenThroughSdk")
    Boolean themeOverriddenThroughSdk = Boolean.FALSE;
    Divider Divider = new Divider();

    PopOverOptions() {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public PopOverOptions m1245clone() {
        try {
            PopOverOptions popOverOptions = (PopOverOptions) super.clone();
            popOverOptions.Title = popOverOptions.Title.m1249clone();
            popOverOptions.Description = popOverOptions.Description.m1239clone();
            popOverOptions.Buttons = popOverOptions.Buttons.m1238clone();
            popOverOptions.SizeAndStyle = popOverOptions.SizeAndStyle.m1248clone();
            popOverOptions.Divider = popOverOptions.Divider.m1240clone();
            return popOverOptions;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
