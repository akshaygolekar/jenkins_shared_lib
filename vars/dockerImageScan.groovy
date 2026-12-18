def call(String ImageName, String ImageTag, String DockerHubUser) {

    sh """
        mkdir -p /var/tmp/trivy-tmp
        export TMPDIR=/var/tmp/trivy-tmp

        trivy --config /dev/null \
        --ignorefile /dev/null \
        image --scanners vuln \
        ${DockerHubUser}/${ImageName}:${ImageTag}
    """
}

// def call(String aws_account_id, String region, String ecr_repoName){
    
//     sh """
//     trivy image ${aws_account_id}.dkr.ecr.${region}.amazonaws.com/${ecr_repoName}:latest > scan.txt
//     cat scan.txt
//     """
// }
