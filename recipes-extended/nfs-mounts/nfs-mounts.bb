DESCRIPTION = "Mount Aos states and storages folders from main node"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = " \
    file://aos-wait-main-node.service.in \
"

S = "${UNPACKDIR}"

FILES:${PN} = " \
    ${systemd_system_unitdir} \
"

do_install() {
    # NFS mounts of main node states and storages require this service (see x-systemd.requires in fstab)
    install -d ${D}${systemd_system_unitdir}
    sed -e 's/@MAIN_NODE_HOSTNAME@/${AOS_MAIN_NODE_HOSTNAME}/' \
        ${S}/aos-wait-main-node.service.in > ${D}${systemd_system_unitdir}/aos-wait-main-node.service
}

RDEPENDS:${PN} = " \
    packagegroup-core-nfs-client \
    bash \
    coreutils \
"
