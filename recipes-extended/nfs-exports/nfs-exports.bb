DESCRIPTION = "Export Aos states and storages folder for other nodes"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = " \
    file://aos-disks.conf \
"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}${sysconfdir}

    echo "/var/aos/ *(ro,no_root_squash,sync,no_wdelay,no_subtree_check,fsid=0)" >> ${D}${sysconfdir}/exports
    echo "/var/aos/storages *(rw,no_root_squash,sync,no_wdelay,no_subtree_check,fsid=1)" >> ${D}${sysconfdir}/exports
    echo "/var/aos/states   *(rw,no_root_squash,sync,no_wdelay,no_subtree_check,fsid=2)" >> ${D}${sysconfdir}/exports

    # Don't start NFS server before Aos disks are mounted, otherwise it exports underlying empty folders
    install -d ${D}${sysconfdir}/systemd/system/nfs-server.service.d
    install -m 0644 ${S}/aos-disks.conf ${D}${sysconfdir}/systemd/system/nfs-server.service.d/10-aos-disks.conf
}

RDEPENDS:${PN} = "packagegroup-core-nfs-server"
