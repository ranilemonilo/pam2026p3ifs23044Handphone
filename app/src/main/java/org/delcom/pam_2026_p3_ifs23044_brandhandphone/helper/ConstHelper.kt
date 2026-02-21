package org.delcom.pam_2026_p3_ifs23044_brandhandphone.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Phones(path = "phones"),
        PhonesDetail(path = "phones/{name}"),
    }
}