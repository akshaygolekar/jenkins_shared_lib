
def call(String project, String ImageTag, String hubUser){
    withCredentials([usernamePassword(
            credentialsId: "dockerhub-creds",
            usernameVariable: "USER",
            passwordVariable: "PASS"
    )]) {
        sh '''
            echo "$PASS" | docker login -u "$USER" --password-stdin
        '''
    }

    // Push Docker image
    sh "docker image push ${hubUser}/${project}:${ImageTag}"

    // Push latest tag only if it exists
    // sh "docker image push ${hubUser}/${project}:latest"
}



// def call(String aws_account_id, String region, String ecr_repoName){
    
//     sh """
//      aws ecr get-login-password --region ${region} | docker login --username AWS --password-stdin ${aws_account_id}.dkr.ecr.${region}.amazonaws.com
//      docker push ${aws_account_id}.dkr.ecr.${region}.amazonaws.com/${ecr_repoName}:latest
//     """
// }
