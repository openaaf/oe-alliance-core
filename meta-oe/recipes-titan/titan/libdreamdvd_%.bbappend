FILESEXTRAPATHS:prepend := "${THISDIR}/libdreamdvd:"
SRC_URI += "file://titan-dvd-aspect.patch"
RDEPENDS:${PN} += "libdvdcss liba52"
RRECOMMENDS:${PN} += "kernel-module-cdrom kernel-module-sr-mod"

