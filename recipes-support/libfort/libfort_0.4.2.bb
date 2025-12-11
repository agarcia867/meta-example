SUMMARY = "A simple ASCII table formatter library"
DESCRIPTION = "libfort is a simple crossplatform library to create formatted ASCII tables"
HOMEPAGE = "https://github.com/seleznevae/libfort"
SECTION = "libs"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=eb8f0c334257858a9c9a50423dfa9405"

SRC_URI = "git://github.com/seleznevae/libfort.git;protocol=https;branch=develop"
SRCREV = "b1c32b67511f4612996b287a1ef4a9df012521d2"

S = "${WORKDIR}/git"

inherit cmake

EXTRA_OECMAKE += "-DFORT_ENABLE_WCHAR=OFF"
EXTRA_OECMAKE += "-DFORT_ENABLE_UTF8=OFF"
EXTRA_OECMAKE += "-DFORT_ENABLE_TESTING=OFF"
EXTRA_OECMAKE += "-DFORT_BUILD_TYPE=common"
EXTRA_OECMAKE += "-DFORT_ENABLE_ASTYLE=OFF"

PACKAGES = "${PN} ${PN}-dev ${PN}-staticdev ${PN}-dbg"

FILES:${PN} = "${libdir}/libfort${SOLIBS}"

FILES:${PN}-dev = "${includedir} \
                   ${libdir}/libfort${SOLIBSDEV} \
                   ${libdir}/cmake"

FILES:${PN}-staticdev += "${libdir}/libfort.a"

FILES:${PN}-dbg += "${libdir}/.debug/libfort*"

do_install:append() {
    rm -rf ${D}${libdir}/pkgconfig/libfort.pc
    rmdir --ignore-fail-on-non-empty ${D}${libdir}/pkgconfig
}

RDEPENDS:${PN}-dev = "${PN}"

BBCLASSEXTEND = "native nativesdk"

