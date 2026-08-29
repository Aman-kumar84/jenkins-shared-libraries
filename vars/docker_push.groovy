def call(Map config = [:]) {
  def imageName = config.imageName ?: error("Image name is required")
  def imageTag = config.imageTag ?: 'latest'
  def credentials = config.credentials ?: 'docker-hub-credentials'

  echo "Pushing Docker image: ${imageName}:${imageTag}"

  withCredentials([usernamePassword(
    credentialsId: credentials,
    usernameVariable: 'Docker_USRENAME',
    passwordVariable: 'DOCKER_PASSWORD'
  )]) {
    sh """"
    echo "\$DOCKER_PASSWORD" | docker login -u "\$DOCKER_USERNAME" --password-stdlin
    docker push ${imageName}:${imageTag}
    docker push ${imageName}:latest
    """
  }
}
