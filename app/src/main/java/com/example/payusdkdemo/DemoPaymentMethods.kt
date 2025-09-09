package com.example.payusdkdemo

import android.content.Context
import com.payu.android.front.sdk.payment_library_payment_chooser.payment_method.external.listener.PaymentMethodsCallback
import com.payu.android.front.sdk.payment_library_payment_chooser.payment_method.external.listener.PosIdListener
import com.payu.android.front.sdk.payment_library_payment_chooser.payment_method.internal.providers.PaymentMethodActions
import com.payu.android.front.sdk.payment_library_payment_methods.model.PaymentMethod
import com.payu.android.front.sdk.payment_library_payment_methods.model.PaymentMethodCreator


class DemoPaymentMethods(context: Context) : PaymentMethodActions(context) {

    private val paymentMethods: List<PaymentMethod> = listOf(
        PaymentMethodCreator.pblBuilder()
            .withName("Name")
            .withValue("B")
            .withBrandImageUrl("https://static.payu.com/images/mobile/logos/pbl_blik.png")
            .withStatus("ENABLED")
            .build(),

        PaymentMethodCreator.cardBuilder()
            .withBrandImageUrl("https://static.payu.com/images/mobile/visa.png")
            .withCardExpirationMonth("12")
            .withCardExpirationYear("2018")
            .withCardNumberMasked("411111******1111")
            .withCardScheme("VS")
            .withValue("VALUE")
            .withPreferred(false)
            .withStatus("ACTIVE")
            .build()
    )


    override fun providePaymentMethods(p0: PaymentMethodsCallback) {
        p0.onFetched(paymentMethods)
    }

    override fun onPaymentMethodRemoved(p0: PaymentMethod) {
    }

    override fun providePosId(posIdListener: PosIdListener) {
        posIdListener.onPosId("123456")
    }
}