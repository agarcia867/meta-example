SUMMARY = "Library for manipulating CIDR netblocks"
DESCRIPTION = "libcidr is a library to handle manipulating CIDR netblocks in \
               IPv4 and IPv6. It is useful for parsing textual representations \
               of addresses and blocks, comparing blocks in various ways, and \
               outputting them in different formats."
HOMEPAGE = "http://www.over-yonder.net/~fullermd/projects/libcidr"
SECTION = "libs"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=9678ca24973564440bb17b30b6c13a0d"

SRC_URI = "https://www.over-yonder.net/~fullermd/projects/libcidr/libcidr-${PV}.tar.xz \
           file://0001-Pass-LDFLAGS-during-linking.patch \
           "
SRC_URI[sha256sum] = "afbe266a9839775a21091b0e44daaf890a46ea4c2d3f5126b3048d82b9bfbbc4"

# tsort is used by the lorder script during linking
DEPENDS = "coreutils-native"

S = "${WORKDIR}/libcidr-${PV}"

EXTRA_OEMAKE = " \
    PREFIX=${prefix} \
    CIDR_LIBDIR=${libdir} \
    CIDR_BINDIR=${bindir} \
    CIDR_INCDIR=${includedir} \
    CIDR_MANDIR=${mandir} \
    CIDR_DOCDIR=${docdir}/${BPN} \
    CIDR_EXDIR=${docdir}/${BPN}/examples \
    DESTDIR=${D} \
    NO_DOCS=1 \
"

do_compile() {
    oe_runmake build
}

do_install() {
    oe_runmake install-lib install-dev install-cidrcalc install-man
}

PACKAGES =+ "${PN}-tools"

FILES:${PN}-tools = "${bindir}/cidrcalc"

RDEPENDS:${PN}-tools = "${PN}"

BBCLASSEXTEND = "native nativesdk"
