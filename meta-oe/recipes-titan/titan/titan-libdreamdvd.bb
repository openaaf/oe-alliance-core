SUMMARY = "DreamDVD library for TitanNit"
SECTION = "multimedia"
LICENSE = "GPLv2"
require conf/license/license-gplv2.inc

PACKAGE_ARCH = "${MACHINE_ARCH}"
DEBIAN_NOAUTONAME:${PN} = "1"
DEBIAN_NOAUTONAME:${PN}-dev = "1"
DEBIAN_NOAUTONAME:${PN}-dbg = "1"
DEBIAN_NOAUTONAME:${PN}-staticdev = "1"

inherit autotools pkgconfig

PREMIRRORS = ""
SRCREV = "${AUTOREV}"
PV = "${@bb.fetch2.get_srcrev(d)}"

SVNDIR = "svn/${PN}"
SRC_URI = "svn://svn.dyndns.tv/svn/titan;module=libdreamdvd;protocol=http;user=buildbin;pswd=buildbin;externals=allowed"

DEPENDS = "libdvdnav libdvdread libdvdcss"
RDEPENDS:${PN} = "libdvdnav libdvdread libdvdcss"
RRECOMMENDS:${PN} = " \
    kernel-module-cdrom \
    kernel-module-sr-mod \
"

S = "${UNPACKDIR}/libdreamdvd"

CFLAGS:append = " \
    -fcommon -Wno-implicit-function-declaration -Wno-incompatible-pointer-types \
"

do_configure() {
    cd ${S}
    if [ ! -d m4 ]; then mkdir m4; fi
    libtoolize --force
    aclocal -I ${STAGING_DIR_TARGET}/usr/share/aclocal
    autoconf
    automake --foreign --add-missing
    ./configure --host=${HOST_SYS} --build=${BUILD_SYS} --prefix=
}

do_compile() {
    cd ${S}
    make clean
    make
}

FILES:${PN} = "${libdir} ${base_libdir}"

do_install() {
    cd ${S}
    make install DESTDIR=${D}
    install -d ${D}${includedir}/dreamdvd
    install -m 0644 ${S}/ddvdlib.h ${D}${includedir}/dreamdvd/
}

