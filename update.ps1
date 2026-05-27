$content = Get-Content -Path "app\src\main\java\com\example\sumatest\AnimeRepository.kt" -Raw

$replacements = @{
    'name = "Death Note"' = 'cover_death_note'
    'name = "Cowboy Bebop"' = 'cover_cowboy_bebop'
    'name = "One Punch Man"' = 'cover_one_punch_man'
    'name = "Jujutsu Kaisen"' = 'cover_jujutsu_kaisen'
    'name = "Cyberpunk: Edgerunners"' = 'cover_cyberpunk'
    'name = "Neon Genesis Evangelion"' = 'cover_evangelion'
    'name = "Samurai Champloo"' = 'cover_samurai_champloo'
    'name = "Demon Slayer \(Kimetsu no Yaiba\)"' = 'cover_demon_slayer'
    'name = "Steins;Gate"' = 'cover_steins_gate'
    'name = "Code Geass: Lelouch of the Rebellion"' = 'cover_code_geass'
    'name = "Mob Psycho 100"' = 'cover_mob_psycho'
    'name = "Parasyte: The Maxim"' = 'cover_parasyte'
    'name = "Erased \(Boku dake ga Inai Machi\)"' = 'cover_erased'
    'name = "Violet Evergarden"' = 'cover_violet_evergarden'
    'name = "Hellsing Ultimate"' = 'cover_hellsing'
    'name = "Kill la Kill"' = 'cover_kill_la_kill'
    'name = "Blue Lock"' = 'cover_blue_lock'
    'name = "Vinland Saga"' = 'cover_vinland_saga'
    'name = "Chainsaw Man"' = 'cover_chainsaw_man'
    'name = "Dr. Stone"' = 'cover_dr_stone'
}

foreach ($key in $replacements.Keys) {
    $val = $replacements[$key]
    $regex = "(?s)($key.*?status = `"Completado`",)"
    $content = $content -replace $regex, "`$1`n            coverResId = R.drawable.$val,"
}

# Add addVoteToEpisode method
$content = $content -replace 'fun getSeasonById\(id: Int\): Season\? = animes.flatMap \{ it.seasons \}.find \{ it.id == id \}', "fun getSeasonById(id: Int): Season? = animes.flatMap { it.seasons }.find { it.id == id }`n`n    fun addVoteToEpisode(episodeId: Int, rating: Float) {`n        val episode = animes.flatMap { it.seasons }.flatMap { it.episodes }.find { it.id == episodeId }`n        episode?.let {`n            it.ratingSum += rating`n            it.votesCount += 1`n        }`n    }"

Set-Content -Path "app\src\main\java\com\example\sumatest\AnimeRepository.kt" -Value $content -NoNewline
