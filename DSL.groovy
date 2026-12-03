import groovy.json.JsonSlurper

def reposJson = new JsonSlurper().parseText(readFileFromWorkspace('repos.json'))

reposJson.repos.each { repo ->
    createPipeline(repo)
}

void createPipeline(Map repo) {
    pipelineJob(repo.jobname) {
        description(repo.description)

        if (repo.jobname == 'HelloGit-2') {
            parameters {
                choiceParam('Gender', ['Female', 'Male', 'Not sure'], 'The first option is the default')
            }
        }

        definition {
            cpsScm {
                scm {
                    git {
                        remote {
                            url(repo.gitrepo)
                        }
                    }
                }
            }
        }
    }
}
