$content = Get-Content -Path "app\src\main\java\com\example\sumatest\AnimeRepository.kt" -Raw

# We need to use a regex replacement with an evaluator to calculate the new ratingSum based on the old one.
$pattern = '(?<prefix>Episode\(\d+,\s*\d+,\s*".*?",\s*)(?<ratingSum>\d+(?:\.\d+)?)f,\s*(?<votesCount>\d+)(?<suffix>\))'

$matchEvaluator = [System.Text.RegularExpressions.MatchEvaluator] {
    param($match)
    
    $prefix = $match.Groups['prefix'].Value
    $ratingSum = [float]$match.Groups['ratingSum'].Value
    $votesCount = [int]$match.Groups['votesCount'].Value
    $suffix = $match.Groups['suffix'].Value
    
    # Calculate old rating
    $oldRating = 0
    if ($votesCount -gt 0) {
        $oldRating = $ratingSum / $votesCount
    }
    
    # New votesCount
    $newVotesCount = 20
    
    # New ratingSum (keep same rating)
    $newRatingSum = $oldRating * $newVotesCount
    
    # Format to 1 decimal place to keep it clean
    $newRatingSumStr = [math]::Round($newRatingSum, 1).ToString("0.0", [System.Globalization.CultureInfo]::InvariantCulture)
    
    return "${prefix}${newRatingSumStr}f, ${newVotesCount}${suffix}"
}

$newContent = [System.Text.RegularExpressions.Regex]::Replace($content, $pattern, $matchEvaluator)

Set-Content -Path "app\src\main\java\com\example\sumatest\AnimeRepository.kt" -Value $newContent -NoNewline
